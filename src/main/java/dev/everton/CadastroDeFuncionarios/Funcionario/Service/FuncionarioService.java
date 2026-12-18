package dev.everton.CadastroDeFuncionarios.Funcionario.Service;

import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import dev.everton.CadastroDeFuncionarios.Funcionario.Repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {
    final private FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }
    
    public List<FuncionarioModel> getFuncionarios(){
        return funcionarioRepository.findAll();
        
    }
    
    public FuncionarioModel findFuncionariosById(Long id){
        Optional<FuncionarioModel> funcionarioModel = funcionarioRepository.findById(id);
        return funcionarioModel.orElse(null);
    }

}
