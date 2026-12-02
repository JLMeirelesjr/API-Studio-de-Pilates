package br.com.studiopilates.api.service;

import java.util.List;

import br.com.studiopilates.api.dtos.AtividadeResponse;
import br.com.studiopilates.api.repository.AtividadeRepository;
import org.springframework.stereotype.Service;

@Service
public class AtividadeService {

    private final AtividadeRepository repository;

    public AtividadeService(AtividadeRepository repository) {
        this.repository = repository;
    }

    public List<AtividadeResponse> listar() {
        return repository.findAll().stream()
                .map(AtividadeResponse::de)
                .toList();
    }
}