package baozi_store.repository;

import baozi_store.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

// Fornece métodos prontos para salvar, listar, buscar e apagar Clientes no banco
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}