package com.isptec.cadernetadigital.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ocorrencia")
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tipo_ocorrencia_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private TipoOcorrencia tipoOcorrencia;

    @Column(name = "gravidade", nullable = false, length = 20)
    private String gravidade;

    @Column(name = "descricao", nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "local", length = 150)
    private String local;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registado_por")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Utilizador registadoPor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alterado_por")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Utilizador alteradoPor;

    @Column(name = "ocorrido_em", nullable = false)
    private LocalDateTime ocorridoEm;

    @Column(name = "alterado_em")
    private LocalDateTime alteradoEm;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TipoOcorrencia getTipoOcorrencia() { return tipoOcorrencia; }
    public void setTipoOcorrencia(TipoOcorrencia tipoOcorrencia) { this.tipoOcorrencia = tipoOcorrencia; }

    public String getGravidade() { return gravidade; }
    public void setGravidade(String gravidade) { this.gravidade = gravidade; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public Utilizador getRegistadoPor() { return registadoPor; }
    public void setRegistadoPor(Utilizador registadoPor) { this.registadoPor = registadoPor; }

    public Utilizador getAlteradoPor() { return alteradoPor; }
    public void setAlteradoPor(Utilizador alteradoPor) { this.alteradoPor = alteradoPor; }

    public LocalDateTime getOcorridoEm() { return ocorridoEm; }
    public void setOcorridoEm(LocalDateTime ocorridoEm) { this.ocorridoEm = ocorridoEm; }

    public LocalDateTime getAlteradoEm() { return alteradoEm; }
    public void setAlteradoEm(LocalDateTime alteradoEm) { this.alteradoEm = alteradoEm; }
}
