package br.com.studiopilates.api.dtos;

import br.com.studiopilates.api.entity.Atividade;

public record AtividadeResponse(Long id, String nome, boolean ativa) {

    public static AtividadeResponse de(Atividade atividade) {
        return new AtividadeResponse(atividade.getId(), atividade.getNome(), atividade.isAtiva());
    }
}