package one.digitalinnovation.gof.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * Implementação concreta do Strategy para pagamento via PIX.
 */
@Component
public class PixStrategy implements PagamentoStrategy {

    @Override
    public boolean processar(BigDecimal valor) {
        System.out.println("Processando pagamento via PIX...");
        System.out.println("Valor: R$ " + valor);
        
        // Simulação de processamento
        try {
            Thread.sleep(500); // PIX é mais rápido
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Pagamento aprovado via PIX!");
        return true;
    }

    @Override
    public String getNomeEstrategia() {
        return "PIX";
    }
}
