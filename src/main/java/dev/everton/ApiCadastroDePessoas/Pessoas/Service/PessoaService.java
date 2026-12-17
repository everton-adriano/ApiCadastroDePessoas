package dev.everton.ApiCadastroDePessoas.Pessoas.Service;

import dev.everton.ApiCadastroDePessoas.Pessoas.Model.PessoaModel;
import dev.everton.ApiCadastroDePessoas.Pessoas.Repository.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {
    final private PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }
    
    public List<PessoaModel> getPessoas(){
        return pessoaRepository.findAll();
        
    }

}
