package dev.everton.ApiCadastroDePessoas.Profissoes.Repository;

import dev.everton.ApiCadastroDePessoas.Profissoes.Model.ProfissoesModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfissoesRepository extends JpaRepository<ProfissoesModel, Long> {
}
