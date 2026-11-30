package baozi_store.repository;

import baozi_store.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

// Fornece métodos prontos para salvar, listar, buscar e apagar Pedidos no banco
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}