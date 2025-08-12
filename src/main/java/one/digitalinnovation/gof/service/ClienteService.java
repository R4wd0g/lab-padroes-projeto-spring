package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Serviço para operações relacionadas a Cliente.
 * Demonstra o padrão Service Layer.
 */
@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    /**
     * Busca todos os clientes.
     * 
     * @return Lista de clientes
     */
    public List<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    /**
     * Busca cliente por ID.
     * 
     * @param id ID do cliente
     * @return Cliente encontrado
     */
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    /**
     * Busca cliente por email.
     * 
     * @param email Email do cliente
     * @return Cliente encontrado
     */
    public Cliente buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    /**
     * Salva um cliente.
     * 
     * @param cliente Cliente a ser salvo
     * @return Cliente salvo
     */
    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    /**
     * Deleta um cliente.
     * 
     * @param id ID do cliente
     */
    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }
}
