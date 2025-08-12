package one.digitalinnovation.gof.strategy;

import java.math.BigDecimal;

/**
 * Interface que define o contrato para estratégias de pagamento.
 * Implementa o padrão Strategy.
 */
public interface PagamentoStrategy {
    
    /**
     * Processa o pagamento usando a estratégia específica.
     * 
     * @param valor Valor a ser pago
     * @return true se o pagamento foi processado com sucesso
     */
    boolean processar(BigDecimal valor);
    
    /**
     * Retorna o nome da estratégia de pagamento.
     * 
     * @return Nome da estratégia
     */
    String getNomeEstrategia();
}
