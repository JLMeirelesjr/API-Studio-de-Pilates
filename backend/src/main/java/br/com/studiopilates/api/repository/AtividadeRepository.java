package br.com.studiopilates.api.repository;

import br.com.studiopilates.api.entity.Atividade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtividadeRepository extends JpaRepository<Atividade, Long> {
}