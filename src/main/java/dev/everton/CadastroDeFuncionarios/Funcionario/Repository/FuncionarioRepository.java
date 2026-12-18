package dev.everton.CadastroDeFuncionarios.Funcionario.Repository;

import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FuncionarioRepository extends JpaRepository<FuncionarioModel, Long> {
  
}
