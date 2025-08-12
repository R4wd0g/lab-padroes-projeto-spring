package one.digitalinnovation.gof.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * Implementação concreta do Strategy para pagamento via cartão de crédito.
 */
@Component
public class CartaoCreditoStrategy implements PagamentoStrategy {

    @Override
    public boolean processar(BigDecimal valor) {
        System.out.println("Processando pagamento via Cartão de Crédito...");
        System.out.println("Valor: R$ " + valor);
        
        // Simulação de processamento
        try {
            Thread.sleep(1000); // Simula tempo de processamento
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Pagamento aprovado via Cartão de Crédito!");
        return true;
    }

    @Override
    public String getNomeEstrategia() {
        return "Cartão de Crédito";
    }
}
