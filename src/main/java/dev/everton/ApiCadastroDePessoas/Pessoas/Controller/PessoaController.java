package dev.everton.ApiCadastroDePessoas.Pessoas.Controller;

import dev.everton.ApiCadastroDePessoas.Pessoas.Model.PessoaModel;
import dev.everton.ApiCadastroDePessoas.Pessoas.Service.PessoaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("pessoas")
public class PessoaController {
    
    final private PessoaService pessoaService;
    
    public PessoaController(PessoaService pessoaService){
        this.pessoaService = pessoaService;
    }
    
    @PostMapping("/cadastrar")
    public String createPessoa() {
        return "Cadastrar";
    }

    @GetMapping("/listar")
    public List<PessoaModel> getPessoa() {
        return pessoaService.getPessoas();
    }
    
    @GetMapping("/listar/{id}")
    public PessoaModel getPessoaById(@PathVariable Long id){
        return pessoaService.getPessoasById(id);
    }

    @PutMapping("/atualizar")
    public String updatePessoa() {
        return "atualizar";
    }
    
    @DeleteMapping("/deletar")
    public String deletePessoa() {
        return "Deletar";
    }


}
