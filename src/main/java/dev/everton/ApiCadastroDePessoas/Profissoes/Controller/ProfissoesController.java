package dev.everton.ApiCadastroDePessoas.Profissoes.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("profissao")
public class ProfissoesController {
    @PostMapping("/cadastar")
    public String createProfissao() {
        return "Cadastrar profissão";
    }
    
    @GetMapping("/consultar")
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
