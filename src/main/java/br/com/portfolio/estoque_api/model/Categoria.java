package br.com.portfolio.estoque_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity 
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank (message = "O nome da categoria é obrigatório")
    @Column (nullable = false, unique = true, length = 100)  
    private String nome;
    @Column (length = 255)
    private String descricao;
    public Categoria (){}
    public Categoria (String nome, String descricao) 
    {this.nome = nome; this.descricao = descricao;}
    public Long getId() 
    {return id;}
    public void setId(Long id) 
    {this.id = id;}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    

}
