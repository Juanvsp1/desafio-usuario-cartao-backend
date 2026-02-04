package com.juan.desafio.usuariocartao.entity;

import jakarta.persistence.*;

/**
 * Entidade que representa o cartão do usuário.
 */
@Entity
public class Cartao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Número do cartão (campo opcional / demonstrativo)
    private String numeroCartao;

    private String nome;

    // Indica se o cartão está ativo ou inativo
    private Boolean status;

    // Tipo do cartão (COMUM, ESTUDANTE, TRABALHADOR)
    @Enumerated(EnumType.STRING)
    private TipoCartao tipoCartao;

    // Relacionamento muitos cartões para um usuário
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Getters e setters
    public Long getId() {
        return id;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public TipoCartao getTipoCartao() {
        return tipoCartao;
    }

    public void setTipoCartao(TipoCartao tipoCartao) {
        this.tipoCartao = tipoCartao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
