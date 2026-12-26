package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Aluno;
import com.isptec.cadernetadigital.entity.Medida;
import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.entity.OcorrenciaAluno;
import com.isptec.cadernetadigital.entity.TipoMedida;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.AlunoRepository;
import com.isptec.cadernetadigital.repository.MedidaRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaAlunoRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaRepository;
import com.isptec.cadernetadigital.repository.TipoMedidaRepository;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class MedidaServiceTest {

    private static final String EMAIL = "coordenador@caderneta.ao";

    @Mock private MedidaRepository medidaRepository;
    @Mock private OcorrenciaRepository ocorrenciaRepository;
    @Mock private AlunoRepository alunoRepository;
    @Mock private TipoMedidaRepository tipoMedidaRepository;
    @Mock private UtilizadorRepository utilizadorRepository;
    @Mock private OcorrenciaAlunoRepository ocorrenciaAlunoRepository;

    private MedidaService service;

    @BeforeEach
    void preparar() {
        service = new MedidaService(medidaRepository, ocorrenciaRepository, alunoRepository,
                tipoMedidaRepository, utilizadorRepository, ocorrenciaAlunoRepository);
        when(medidaRepository.save(any(Medida.class))).thenAnswer(i -> i.getArgument(0));
    }

    /** Monta uma ocorrencia (id 1) com o aluno (id 2) no papel indicado e um tipo de medida (id 3). */
    private void cenario(String papel, boolean tipoApoio, boolean alunoAtivo) {
        Ocorrencia ocorrencia = new Ocorrencia();
        ocorrencia.setId(1L);

        Aluno aluno = new Aluno();
        aluno.setId(2L);
        aluno.setNome("Ana Silva");
        aluno.setAtivo(alunoAtivo);

        TipoMedida tipo = new TipoMedida();
        tipo.setId(3L);
        tipo.setApoio(tipoApoio);
        tipo.setAtivo(true);

        Utilizador utilizador = new Utilizador();
        utilizador.setId(4L);
        utilizador.setEmail(EMAIL);
        utilizador.setAtivo(true);

        OcorrenciaAluno participacao = new OcorrenciaAluno();
        participacao.setPapel(papel);

        when(ocorrenciaRepository.findById(1L)).thenReturn(Optional.of(ocorrencia));
        when(alunoRepository.findById(2L)).thenReturn(Optional.of(aluno));
        when(tipoMedidaRepository.findById(3L)).thenReturn(Optional.of(tipo));
        when(utilizadorRepository.findByEmail(EMAIL)).thenReturn(Optional.of(utilizador));
        when(ocorrenciaAlunoRepository.findByOcorrenciaIdAndAlunoId(1L, 2L)).thenReturn(Optional.of(participacao));
    }

    private Medida medidaComPrazo(LocalDate prazo) {
        Medida medida = new Medida();
        medida.setDescricao("Teste");
        medida.setDataInicio(LocalDate.now());
        medida.setDataLimite(prazo);
        return medida;
    }

    @Test
    void autorRecebeMedidaDisciplinar() {
        cenario("autor", false, true);

        Medida criada = service.criar(medidaComPrazo(LocalDate.now().plusDays(5)), 1L, 2L, 3L, EMAIL);

        assertEquals("pendente", criada.getEstado());
        assertEquals(EMAIL, criada.getResponsavel().getEmail());
    }

    @Test
    void vitimaNaoRecebeMedidaDisciplinar() {
        cenario("vitima", false, true);

        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> service.criar(medidaComPrazo(LocalDate.now().plusDays(5)), 1L, 2L, 3L, EMAIL));

        assertTrue(erro.getMessage().contains("disciplinar"));
    }

    @Test
    void vitimaRecebeMedidaDeApoio() {
        cenario("vitima", true, true);

        Medida criada = service.criar(medidaComPrazo(LocalDate.now().plusDays(5)), 1L, 2L, 3L, EMAIL);

        assertEquals("pendente", criada.getEstado());
    }

    @Test
    void testemunhaNaoRecebeMedidaDisciplinar() {
        cenario("testemunha", false, true);

        assertThrows(IllegalArgumentException.class,
                () -> service.criar(medidaComPrazo(LocalDate.now().plusDays(5)), 1L, 2L, 3L, EMAIL));
    }

    @Test
    void prazoNoPassadoERejeitado() {
        cenario("autor", false, true);

        assertThrows(IllegalArgumentException.class,
                () -> service.criar(medidaComPrazo(LocalDate.now().minusDays(10)), 1L, 2L, 3L, EMAIL));
    }

    @Test
    void alunoInativoNaoRecebeMedida() {
        cenario("autor", false, false);

        assertThrows(IllegalArgumentException.class,
                () -> service.criar(medidaComPrazo(LocalDate.now().plusDays(5)), 1L, 2L, 3L, EMAIL));
    }

    @Test
    void idVindoNoCorpoDoPedidoEIgnorado() {
        cenario("autor", false, true);
        Medida medida = medidaComPrazo(LocalDate.now().plusDays(5));
        medida.setId(99L);

        Medida criada = service.criar(medida, 1L, 2L, 3L, EMAIL);

        assertNull(criada.getId());
    }

    @Test
    void estadoInvalidoERejeitado() {
        Medida existente = new Medida();
        existente.setEstado("pendente");
        when(medidaRepository.findById(10L)).thenReturn(Optional.of(existente));

        assertThrows(IllegalArgumentException.class,
                () -> service.atualizarEstado(10L, "xpto", null, EMAIL));
    }
}