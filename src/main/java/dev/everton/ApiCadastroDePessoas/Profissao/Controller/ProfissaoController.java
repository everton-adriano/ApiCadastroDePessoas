package dev.everton.ApiCadastroDePessoas.Profissao.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("profissoes")
public class ProfissaoController {
    @PostMapping("/cadastar")
    public String createProfissao() {
        return "Cadastrar profissão";
    }
    
    @GetMapping("/listar")
    public String getProfissao() {
        return "Consultar profissão";
    }

    @PutMapping("/atualizar")
    public String updateProfissao() {
        return "Atualizar profissão";
    }

    @DeleteMapping("/deletar")
    public String deleteProfissao() {
        return "Deletar profissao";
    }
}
