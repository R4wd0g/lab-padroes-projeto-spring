package one.digitalinnovation.gof;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicação Spring Boot que demonstra implementações práticas de Padrões de Projeto (GoF).
 * 
 * Padrões implementados:
 * - Strategy: Diferentes estratégias de pagamento (Cartão, PIX, Boleto)
 * - Facade: Simplificação do processamento de pedidos
 * - Singleton: Configuração da aplicação (via Spring)
 * 
 * Recursos adicionais:
 * - JPA/Hibernate para persistência
 * - H2 Database para testes
 * - REST API para demonstração
 * - Demonstração automática via CommandLineRunner
 * 
 * @author Digital Innovation One
 * @version 1.0.0
 */
@SpringBootApplication
public class LabPadroesProjetoSpringApplication {

	public static void main(String[] args) {
		System.out.println("🚀 Iniciando aplicação de Padrões de Projeto com Spring Boot...");
		SpringApplication.run(LabPadroesProjetoSpringApplication.class, args);
	}

}
