package dev.everton.CadastroDeFuncionarios.Funcionario.Controller;

import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import dev.everton.CadastroDeFuncionarios.Funcionario.Service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("funcionarios")
public class FuncionarioController {
    
    final private FuncionarioService funcionarioService;
    
    public FuncionarioController(FuncionarioService funcionarioService){
        this.funcionarioService = funcionarioService;
    }
    
    @PostMapping("/cadastrar")
    public String createFuncionario() {
        return "Cadastrar";
    }

    @GetMapping("/listar")
    public List<FuncionarioModel> getFuncionarios() {
        return funcionarioService.getFuncionarios();
    }
    
    @GetMapping("/listar/{id}")
    public FuncionarioModel findFuncionarioById(@PathVariable Long id){
        return funcionarioService.findFuncionariosById(id);
    }

    @PutMapping("/atualizar")
    public String updateFuncionario() {
        return "atualizar";
    }
    
    @DeleteMapping("/deletar")
    public String deleteFuncionario() {
        return "Deletar";
    }


}
