package dev.everton.ApiCadastroDePessoas.Profissao.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.everton.ApiCadastroDePessoas.Pessoas.Model.PessoaModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_profissoes")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProfissaoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String nivel;

    @OneToMany(mappedBy = "profissoes")
    @JsonIgnore
    private List<PessoaModel> pessoa;
}

