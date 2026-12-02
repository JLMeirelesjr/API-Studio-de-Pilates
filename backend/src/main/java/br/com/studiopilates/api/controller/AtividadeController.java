package br.com.studiopilates.api.controller;

import java.util.List;

import br.com.studiopilates.api.dtos.AtividadeResponse;
import br.com.studiopilates.api.service.AtividadeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/atividades")
public class AtividadeController {

    private final AtividadeService service;

    public AtividadeController(AtividadeService service) {
        this.service = service;
    }

    @GetMapping
    public List<AtividadeResponse> listar() {
        return service.listar();
    }
}