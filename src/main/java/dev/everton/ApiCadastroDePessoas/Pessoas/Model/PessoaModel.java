package dev.everton.ApiCadastroDePessoas.Pessoas.Model;

import dev.everton.ApiCadastroDePessoas.Profissoes.Model.ProfissoesModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_pessoas")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class PessoaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int idade;
    
    @Column(unique = true)
    private String email;
    
    @ManyToOne
    @JoinColumn(name = "missoes_id")
    private ProfissoesModel profissoes;
}
