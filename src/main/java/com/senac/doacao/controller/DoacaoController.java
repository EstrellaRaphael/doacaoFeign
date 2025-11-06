package com.senac.doacao.controller;

import com.senac.doacao.dto.DoacaoDtoRequest;
import com.senac.doacao.entity.Doacao;
import com.senac.doacao.service.DoacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/doacoes")
@CrossOrigin("*")
public class DoacaoController {

    private final DoacaoService doacaoService;

    public DoacaoController(DoacaoService doacaoService) {
        this.doacaoService = doacaoService;
    }

    @PostMapping("/criarDoacao")
    public Doacao criarDoacao(@RequestBody DoacaoDtoRequest request) {
        return doacaoService.criarDoacao(request);
    }

    @GetMapping("/obterDoacoesDoUsuario/{idDoador}")
    public List<Doacao> listarDoacoesPorDoador(@PathVariable int idDoador) {
        return doacaoService.listarDoacoesPorDoador(idDoador);
    }
}
