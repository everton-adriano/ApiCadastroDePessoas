package dev.everton.ApiCadastroDePessoas.Pessoas.Repository;

import dev.everton.ApiCadastroDePessoas.Pessoas.Model.PessoaModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PessoaRepository extends JpaRepository<PessoaModel, Long> {
  
}
