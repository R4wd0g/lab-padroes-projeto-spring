package one.digitalinnovation.gof.controller;

import one.digitalinnovation.gof.facade.ProcessamentoPedidoFacade;
import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.service.ClienteService;
import one.digitalinnovation.gof.service.PagamentoService;
import one.digitalinnovation.gof.singleton.ConfiguracaoAplicacao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST que demonstra todos os padrões implementados.
 */
@RestController
@RequestMapping("/api")
public class PadroesProjetoController {

    @Autowired
    private ProcessamentoPedidoFacade processamentoPedidoFacade;
    
    @Autowired
    private ClienteService clienteService;
    
    @Autowired
    private PagamentoService pagamentoService;
    
    @Autowired
    private ConfiguracaoAplicacao configuracaoAplicacao;

    /**
     * Endpoint de boas-vindas que mostra as configurações da aplicação.
     */
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> boasVindas() {
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "🎉 Bem-vindo ao " + configuracaoAplicacao.obterConfiguracao("app.nome"));
        response.put("versao", configuracaoAplicacao.obterConfiguracao("app.versao"));
        response.put("autor", configuracaoAplicacao.obterConfiguracao("app.autor"));
        response.put("padroes_implementados", List.of("Strategy", "Facade", "Singleton"));
        
        return ResponseEntity.ok(response);
    }

    /**
     * Demonstra o padrão Facade - processa pedido completo em uma única chamada.
     * 
     * POST /api/pedidos/processar
     * {
     *   "emailCliente": "joao@email.com",
     *   "descricao": "Produto XYZ",
     *   "valor": 100.50,
     *   "metodoPagamento": "pixStrategy"
     * }
     */
    @PostMapping("/pedidos/processar")
    public ResponseEntity<Map<String, Object>> processarPedidoCompleto(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String emailCliente = (String) request.get("emailCliente");
            String descricao = (String) request.get("descricao");
            BigDecimal valor = new BigDecimal(request.get("valor").toString());
            String metodoPagamento = (String) request.get("metodoPagamento");
            
            // Usando o padrão Facade
            boolean sucesso = processamentoPedidoFacade.processarPedidoCompleto(
                emailCliente, descricao, valor, metodoPagamento
            );
            
            response.put("sucesso", sucesso);
            response.put("mensagem", sucesso ? "Pedido processado com sucesso!" : "Falha no processamento do pedido");
            response.put("padrao_utilizado", "Facade Pattern");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("sucesso", false);
            response.put("erro", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * Demonstra o padrão Strategy - processa pagamento com estratégia específica.
     * 
     * POST /api/pagamentos/processar
     * {
     *   "valor": 150.00,
     *   "estrategia": "cartaoCreditoStrategy"
     * }
     */
    @PostMapping("/pagamentos/processar")
    public ResponseEntity<Map<String, Object>> processarPagamento(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            BigDecimal valor = new BigDecimal(request.get("valor").toString());
            String estrategia = (String) request.get("estrategia");
            
            // Usando o padrão Strategy
            boolean sucesso = pagamentoService.processarPagamento(estrategia, valor);
            
            response.put("sucesso", sucesso);
            response.put("valor", valor);
            response.put("estrategia_utilizada", estrategia);
            response.put("padrao_utilizado", "Strategy Pattern");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("sucesso", false);
            response.put("erro", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * Lista estratégias de pagamento disponíveis.
     */
    @GetMapping("/pagamentos/estrategias")
    public ResponseEntity<Map<String, Object>> listarEstrategias() {
        Map<String, Object> response = new HashMap<>();
        
        // Captura a saída do console temporariamente
        pagamentoService.listarEstrategiasDisponiveis();
        
        response.put("estrategias_disponiveis", List.of(
            "cartaoCreditoStrategy",
            "pixStrategy", 
            "boletoStrategy"
        ));
        response.put("padrao_utilizado", "Strategy Pattern");
        
        return ResponseEntity.ok(response);
    }

    /**
     * Demonstra o padrão Singleton - obtém configurações da aplicação.
     */
    @GetMapping("/configuracoes")
    public ResponseEntity<Map<String, Object>> obterConfiguracoes() {
        Map<String, Object> response = new HashMap<>();
        
        // Usando o padrão Singleton
        Map<String, String> configuracoes = configuracaoAplicacao.obterTodasConfiguracoes();
        
        response.put("configuracoes", configuracoes);
        response.put("padrao_utilizado", "Singleton Pattern (via Spring)");
        response.put("observacao", "Spring garante que apenas uma instância da classe ConfiguracaoAplicacao seja criada");
        
        return ResponseEntity.ok(response);
    }

    /**
     * Lista todos os clientes.
     */
    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> listarClientes() {
        return ResponseEntity.ok(clienteService.buscarTodos());
    }

    /**
     * Cria um novo cliente.
     * 
     * POST /api/clientes
     * {
     *   "nome": "João Silva",
     *   "email": "joao@email.com"
     * }
     */
    @PostMapping("/clientes")
    public ResponseEntity<Cliente> criarCliente(@RequestBody Cliente cliente) {
        Cliente clienteSalvo = clienteService.salvar(cliente);
        return ResponseEntity.ok(clienteSalvo);
    }
}
