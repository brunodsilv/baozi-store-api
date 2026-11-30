package baozi_store.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Representa um pedido simples feito por um cliente para um produto
@Entity
@Table(name = "pedidos")
public class Pedido {

    // Identificador único do pedido
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID do cliente que realizou a compra
    @Column(nullable = false)
    private Long clienteId;

    // ID do produto que foi comprado
    @Column(nullable = false)
    private Long produtoId;

    // Quantidade de unidades compradas nesse pedido
    @Column(nullable = false)
    private Integer quantidade;

    // Construtor vazio obrigatório para o JPA
    public Pedido() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}