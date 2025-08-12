package one.digitalinnovation.gof.repository;

import one.digitalinnovation.gof.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository para Pedido.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
    /**
     * Busca pedidos por cliente ID.
     * 
     * @param clienteId ID do cliente
     * @return Lista de pedidos do cliente
     */
    List<Pedido> findByClienteId(Long clienteId);
    
    /**
     * Busca pedidos por status.
     * 
     * @param status Status do pedido
     * @return Lista de pedidos com o status especificado
     */
    List<Pedido> findByStatus(String status);
}
