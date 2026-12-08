package com.isptec.cadernetadigital.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "ocorrencia_externo")
public class OcorrenciaExterno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ocorrencia_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Ocorrencia ocorrencia;

    @Column(name = "nome", nullable = false, length = 120)
    private String nome;

    @Column(name = "papel", nullable = false, length = 20)
    private String papel;

    @Column(name = "observacoes", columnDefinition = "text")
    private String observacoes;

    @Column(name = "contacto", length = 100)
    private String contacto;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Ocorrencia getOcorrencia() { return ocorrencia; }
    public void setOcorrencia(Ocorrencia ocorrencia) { this.ocorrencia = ocorrencia; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getPapel() { return papel; }
    public void setPapel(String papel) { this.papel = papel; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }
}
