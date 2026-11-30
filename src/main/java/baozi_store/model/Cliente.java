package baozi_store.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

// Indica que esta classe representa uma tabela no banco de dados
@Entity
@Table(name = "clientes")
public class Cliente {

    // Chave primária gerada automaticamente pelo banco (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do cliente (campo obrigatório)
    @Column(nullable = false)
    private String nome;

    // Data em que o cliente foi cadastrado (formato YYYY-MM-DD)
    private LocalDate clienteDesde;

    // Construtor vazio obrigatório para o JPA funcionar
    public Cliente() {
    }

    // Getters e Setters para acessar e alterar os dados
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }
}