package dev.everton.ApiCadastroDePessoas.Profissao.Repository;

import dev.everton.ApiCadastroDePessoas.Profissao.Model.ProfissaoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfissaoRepository extends JpaRepository<ProfissaoModel, Long> {
}
