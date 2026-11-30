package baozi_store.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

// Indica que esta classe vira a tabela "produtos" no banco
@Entity
@Table(name = "produtos")
public class Produto {

    // Identificador único gerado automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do produto vendido pela loja
    @Column(nullable = false)
    private String nome;

    // Preço unitário com 2 casas decimais (BigDecimal evita erro de arredondamento)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    // Indica se o produto está disponível em estoque (true ou false)
    @Column(nullable = false)
    private Boolean estoque;

    // Construtor vazio obrigatório para o JPA
    public Produto() {
    }

    // Getters e Setters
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

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Boolean getEstoque() {
        return estoque;
    }

    public void setEstoque(Boolean estoque) {
        this.estoque = estoque;
    }
}