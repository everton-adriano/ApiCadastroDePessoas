package dev.everton.ApiCadastroDePessoas.Pessoas.Service;

import dev.everton.ApiCadastroDePessoas.Pessoas.Model.PessoaModel;
import dev.everton.ApiCadastroDePessoas.Pessoas.Repository.PessoaRepository;
import org.hibernate.query.NativeQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {
    final private PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }
    
    public List<PessoaModel> getPessoas(){
        return pessoaRepository.findAll();
        
    }
    
    public PessoaModel getPessoasById(Long id){
        Optional<PessoaModel> pessoaModel = pessoaRepository.findById(id);
        return pessoaModel.orElse(null);
    }

}
