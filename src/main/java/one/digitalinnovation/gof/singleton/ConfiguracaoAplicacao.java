package one.digitalinnovation.gof.singleton;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe que demonstra o padrão Singleton utilizando Spring.
 * O Spring garante que apenas uma instância desta classe seja criada (singleton por padrão).
 */
@Component
public class ConfiguracaoAplicacao {

    private Map<String, String> configuracoes;
    
    @PostConstruct
    public void inicializar() {
        System.out.println("🔧 Inicializando Configuração da Aplicação (Singleton)");
        configuracoes = new HashMap<>();
        
        // Configurações padrão da aplicação
        configuracoes.put("app.nome", "Sistema de Pedidos com Padrões de Projeto");
        configuracoes.put("app.versao", "1.0.0");
        configuracoes.put("app.autor", "Digital Innovation One");
        configuracoes.put("pagamento.timeout", "30");
        configuracoes.put("pedido.status.default", "PENDENTE");
        
        System.out.println("✅ Configurações carregadas com sucesso!");
        listarConfiguracoes();
    }
    
    /**
     * Obtém uma configuração pelo nome.
     * 
     * @param chave Nome da configuração
     * @return Valor da configuração
     */
    public String obterConfiguracao(String chave) {
        return configuracoes.get(chave);
    }
    
    /**
     * Define uma configuração.
     * 
     * @param chave Nome da configuração
     * @param valor Valor da configuração
     */
    public void definirConfiguracao(String chave, String valor) {
        configuracoes.put(chave, valor);
        System.out.println("🔧 Configuração atualizada: " + chave + " = " + valor);
    }
    
    /**
     * Lista todas as configurações.
     */
    public void listarConfiguracoes() {
        System.out.println("=== CONFIGURAÇÕES DA APLICAÇÃO ===");
        configuracoes.forEach((chave, valor) -> {
            System.out.println(chave + " = " + valor);
        });
        System.out.println("===================================\n");
    }
    
    /**
     * Obtém todas as configurações.
     * 
     * @return Map com todas as configurações
     */
    public Map<String, String> obterTodasConfiguracoes() {
        return new HashMap<>(configuracoes);
    }
}
