package one.digitalinnovation.gof.demo;

import one.digitalinnovation.gof.facade.ProcessamentoPedidoFacade;
import one.digitalinnovation.gof.service.PagamentoService;
import one.digitalinnovation.gof.singleton.ConfiguracaoAplicacao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * Classe de demonstração que executa exemplos dos padrões implementados.
 * Executa automaticamente quando a aplicação inicia.
 */
@Component
public class PadroesProjetoDemo implements CommandLineRunner {

    @Autowired
    private ProcessamentoPedidoFacade processamentoPedidoFacade;
    
    @Autowired
    private PagamentoService pagamentoService;
    
    @Autowired
    private ConfiguracaoAplicacao configuracaoAplicacao;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 DEMONSTRAÇÃO DOS PADRÕES DE PROJETO");
        System.out.println("=".repeat(60));
        
        // Aguarda um pouco para garantir que tudo foi inicializado
        Thread.sleep(1000);
        
        // 1. Demonstra o padrão Singleton
        demonstrarSingleton();
        
        // 2. Demonstra o padrão Strategy
        demonstrarStrategy();
        
        // 3. Demonstra o padrão Facade
        demonstrarFacade();
        
        System.out.println("=".repeat(60));
        System.out.println("✅ DEMONSTRAÇÃO CONCLUÍDA!");
        System.out.println("💡 Acesse http://localhost:8080/api/ para testar via REST API");
        System.out.println("=".repeat(60) + "\n");
    }

    private void demonstrarSingleton() {
        System.out.println("\n📋 === DEMONSTRANDO PADRÃO SINGLETON ===");
        
        // O Spring garante que ConfiguracaoAplicacao seja singleton
        configuracaoAplicacao.listarConfiguracoes();
        
        // Modificando uma configuração
        configuracaoAplicacao.definirConfiguracao("demo.executada", "true");
        
        System.out.println("✅ Singleton Pattern demonstrado via Spring Dependency Injection\n");
    }

    private void demonstrarStrategy() {
        System.out.println("📋 === DEMONSTRANDO PADRÃO STRATEGY ===");
        
        // Lista estratégias disponíveis
        pagamentoService.listarEstrategiasDisponiveis();
        
        BigDecimal valor = new BigDecimal("99.90");
        
        // Testa diferentes estratégias de pagamento
        System.out.println("💳 Testando Cartão de Crédito:");
        pagamentoService.processarPagamento("cartaoCreditoStrategy", valor);
        
        System.out.println("📱 Testando PIX:");
        pagamentoService.processarPagamento("pixStrategy", valor);
        
        System.out.println("🧾 Testando Boleto:");
        pagamentoService.processarPagamento("boletoStrategy", valor);
        
        System.out.println("✅ Strategy Pattern demonstrado com diferentes formas de pagamento\n");
    }

    private void demonstrarFacade() {
        System.out.println("📋 === DEMONSTRANDO PADRÃO FACADE ===");
        
        // O Facade simplifica todo o processo em uma única chamada
        System.out.println("🎯 Processando pedido completo usando Facade...\n");
        
        boolean sucesso = processamentoPedidoFacade.processarPedidoCompleto(
            "maria@exemplo.com",
            "Notebook Gamer",
            new BigDecimal("2499.99"),
            "pixStrategy"
        );
        
        if (sucesso) {
            System.out.println("✅ Facade Pattern demonstrado: processo complexo simplificado em uma única operação");
        } else {
            System.out.println("❌ Houve algum problema no processamento");
        }
        
        System.out.println();
    }
}
