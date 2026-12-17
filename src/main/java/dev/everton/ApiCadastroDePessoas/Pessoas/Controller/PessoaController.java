package dev.everton.ApiCadastroDePessoas.Pessoas.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("pessoa")
public class PessoaController {
    @PostMapping("/cadastrar")
    public String createPessoa() {
        return "Cadatrar";
    }

    @GetMapping("/consultar")
    public String getPessoa() {
        return "Consultar";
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
