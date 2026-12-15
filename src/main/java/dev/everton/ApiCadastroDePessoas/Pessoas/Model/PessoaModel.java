package dev.everton.ApiCadastroDePessoas.Pessoas.Model;

import dev.everton.ApiCadastroDePessoas.Profissoes.Model.ProfissoesModel;
import jakarta.persistence.*;
import org.hibernate.mapping.Join;

import java.util.List;

@Entity
@Table(name = "tb_pessoas")
public class PessoaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int idade;
    private String email;
    @ManyToOne
    @JoinColumn(name = "missoes_id")
    private ProfissoesModel profissoes;

    public PessoaModel() {
    }

    public PessoaModel(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public PessoaModel(Long id, String nome, int idade, String email, ProfissoesModel profissoes) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.profissoes = profissoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ProfissoesModel getProfissoes() {
        return profissoes;
    }

    public void setProfissoes(ProfissoesModel profissoes) {
        this.profissoes = profissoes;
    }
}
