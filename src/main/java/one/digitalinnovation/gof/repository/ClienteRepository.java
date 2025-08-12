package one.digitalinnovation.gof.repository;

import one.digitalinnovation.gof.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository para Cliente.
 * Spring Data JPA implementa automaticamente o padrão Repository.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    /**
     * Busca cliente por email.
     * 
     * @param email Email do cliente
     * @return Cliente encontrado ou null
     */
    Cliente findByEmail(String email);
}
