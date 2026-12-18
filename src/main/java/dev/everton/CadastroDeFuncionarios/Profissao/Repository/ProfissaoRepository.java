package dev.everton.CadastroDeFuncionarios.Profissao.Repository;

import dev.everton.CadastroDeFuncionarios.Profissao.Model.ProfissaoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfissaoRepository extends JpaRepository<ProfissaoModel, Long> {
}
