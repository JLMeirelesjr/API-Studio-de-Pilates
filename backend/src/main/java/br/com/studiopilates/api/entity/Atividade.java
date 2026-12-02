package br.com.studiopilates.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "atividade")
public class Atividade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nome;

    @Column(nullable = false)
    private boolean ativa = true;

    protected Atividade() {
        // exigido pelo JPA
    }

    public Atividade(String nome) {
        this.nome = nome;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public boolean isAtiva() { return ativa; }
}