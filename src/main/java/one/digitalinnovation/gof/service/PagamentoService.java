package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.strategy.PagamentoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Serviço responsável por processar pagamentos usando diferentes estratégias.
 * Implementa o padrão Strategy + Context.
 */
@Service
public class PagamentoService {

    // Spring injeta automaticamente todas as implementações de PagamentoStrategy
    @Autowired
    private Map<String, PagamentoStrategy> strategies;

    /**
     * Processa pagamento usando a estratégia especificada.
     * 
     * @param tipoStrategy Nome da estratégia (cartaoCreditoStrategy, pixStrategy, boletoStrategy)
     * @param valor Valor a ser pago
     * @return true se o pagamento foi processado com sucesso
     */
    public boolean processarPagamento(String tipoStrategy, BigDecimal valor) {
        PagamentoStrategy strategy = strategies.get(tipoStrategy);
        
        if (strategy == null) {
            throw new IllegalArgumentException("Estratégia de pagamento não encontrada: " + tipoStrategy);
        }
        
        System.out.println("=== PROCESSANDO PAGAMENTO ===");
        System.out.println("Estratégia selecionada: " + strategy.getNomeEstrategia());
        
        boolean resultado = strategy.processar(valor);
        
        if (resultado) {
            System.out.println("✅ Pagamento processado com sucesso!");
        } else {
            System.out.println("❌ Falha no processamento do pagamento!");
        }
        
        System.out.println("===============================\n");
        
        return resultado;
    }

    /**
     * Lista todas as estratégias disponíveis.
     */
    public void listarEstrategiasDisponiveis() {
        System.out.println("=== ESTRATÉGIAS DISPONÍVEIS ===");
        strategies.forEach((nome, strategy) -> {
            System.out.println("- " + nome + " (" + strategy.getNomeEstrategia() + ")");
        });
        System.out.println("===============================\n");
    }
}
