package one.digitalinnovation.gof.facade;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.Pedido;
import one.digitalinnovation.gof.service.ClienteService;
import one.digitalinnovation.gof.service.PagamentoService;
import one.digitalinnovation.gof.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * Facade que simplifica as operações de processamento de pedidos.
 * Implementa o padrão Facade, encapsulando a complexidade dos serviços.
 */
@Component
public class ProcessamentoPedidoFacade {

    @Autowired
    private ClienteService clienteService;
    
    @Autowired
    private PagamentoService pagamentoService;
    
    @Autowired
    private PedidoRepository pedidoRepository;

    /**
     * Processa um pedido completo: valida cliente, cria pedido e processa pagamento.
     * Este método encapsula toda a complexidade do processo em uma única operação.
     * 
     * @param emailCliente Email do cliente
     * @param descricaoPedido Descrição do pedido
     * @param valor Valor do pedido
     * @param metodoPagamento Método de pagamento (cartaoCreditoStrategy, pixStrategy, boletoStrategy)
     * @return true se o pedido foi processado com sucesso
     */
    public boolean processarPedidoCompleto(String emailCliente, String descricaoPedido, 
                                         BigDecimal valor, String metodoPagamento) {
        
        System.out.println("🚀 INICIANDO PROCESSAMENTO DE PEDIDO COMPLETO");
        System.out.println("=============================================");
        
        try {
            // 1. Buscar ou criar cliente
            Cliente cliente = validarOuCriarCliente(emailCliente);
            
            // 2. Criar pedido
            Pedido pedido = criarPedido(cliente, descricaoPedido, valor);
            
            // 3. Processar pagamento
            boolean pagamentoSucesso = pagamentoService.processarPagamento(metodoPagamento, valor);
            
            // 4. Atualizar status do pedido
            if (pagamentoSucesso) {
                pedido.setStatus("PAGO");
                System.out.println("✅ Status do pedido atualizado para: PAGO");
            } else {
                pedido.setStatus("PAGAMENTO_FALHOU");
                System.out.println("❌ Status do pedido atualizado para: PAGAMENTO_FALHOU");
            }
            
            // 5. Salvar pedido final
            pedidoRepository.save(pedido);
            
            System.out.println("📋 Pedido final: " + pedido);
            System.out.println("=============================================\n");
            
            return pagamentoSucesso;
            
        } catch (Exception e) {
            System.out.println("❌ Erro no processamento: " + e.getMessage());
            return false;
        }
    }

    /**
     * Valida se o cliente existe, caso não exista, cria um novo.
     * 
     * @param email Email do cliente
     * @return Cliente validado ou criado
     */
    private Cliente validarOuCriarCliente(String email) {
        Cliente cliente = clienteService.buscarPorEmail(email);
        
        if (cliente == null) {
            System.out.println("👤 Cliente não encontrado. Criando novo cliente...");
            cliente = new Cliente("Cliente " + email.split("@")[0], email);
            cliente = clienteService.salvar(cliente);
            System.out.println("✅ Novo cliente criado: " + cliente);
        } else {
            System.out.println("👤 Cliente encontrado: " + cliente);
        }
        
        return cliente;
    }

    /**
     * Cria um novo pedido.
     * 
     * @param cliente Cliente do pedido
     * @param descricao Descrição do pedido
     * @param valor Valor do pedido
     * @return Pedido criado
     */
    private Pedido criarPedido(Cliente cliente, String descricao, BigDecimal valor) {
        System.out.println("📋 Criando pedido...");
        Pedido pedido = new Pedido(cliente, descricao, valor);
        pedido = pedidoRepository.save(pedido);
        System.out.println("✅ Pedido criado: " + pedido);
        return pedido;
    }
}
