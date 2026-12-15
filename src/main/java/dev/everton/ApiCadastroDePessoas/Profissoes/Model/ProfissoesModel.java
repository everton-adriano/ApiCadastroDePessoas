package dev.everton.ApiCadastroDePessoas.Profissoes.Model;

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

public class ProfissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String nivel;

    @OneToMany(mappedBy = "profissoes")
    private List<PessoaModel> pessoa;
}

