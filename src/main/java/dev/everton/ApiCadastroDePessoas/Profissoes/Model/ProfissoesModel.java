package dev.everton.ApiCadastroDePessoas.Profissoes.Model;

import dev.everton.ApiCadastroDePessoas.Pessoas.Model.PessoaModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tb_profissoes")
public class ProfissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String nivel;

    @OneToMany(mappedBy = "profissoes")
    private List<PessoaModel> pessoa;

    public ProfissoesModel() {
    }

    public ProfissoesModel(String nome, String nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public ProfissoesModel(Long id, String nome, String nivel, List<PessoaModel> pessoa) {
        this.id = id;
        this.nome = nome;
        this.nivel = nivel;
        this.pessoa = pessoa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public List<PessoaModel> getPessoa() {
        return pessoa;
    }

    public void setPessoa(List<PessoaModel> pessoa) {
        this.pessoa = pessoa;
    }
}

