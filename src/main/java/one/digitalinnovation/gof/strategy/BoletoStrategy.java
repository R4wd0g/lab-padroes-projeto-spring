package one.digitalinnovation.gof.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * Implementação concreta do Strategy para pagamento via boleto bancário.
 */
@Component
public class BoletoStrategy implements PagamentoStrategy {

    @Override
    public boolean processar(BigDecimal valor) {
        System.out.println("Processando pagamento via Boleto Bancário...");
        System.out.println("Valor: R$ " + valor);
        
        // Simulação de processamento
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Boleto gerado com sucesso! Aguardando pagamento...");
        return true;
    }

    @Override
    public String getNomeEstrategia() {
        return "Boleto Bancário";
    }
}
