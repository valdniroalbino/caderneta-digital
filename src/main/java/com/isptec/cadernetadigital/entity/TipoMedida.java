package com.isptec.cadernetadigital.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tipo_medida")
public class TipoMedida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, unique = true, length = 120)
    private String nome;

    @Column(name = "apoio", nullable = false)
    private Boolean apoio = false;

    @Column(name = "ativo", nullable = false)
    private Boolean ativo = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Boolean getApoio() { return apoio; }
    public void setApoio(Boolean apoio) { this.apoio = apoio; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
}
