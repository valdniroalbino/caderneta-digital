--
-- PostgreSQL database dump
--

\restrict 7whAHQmgleB5Isax5TjQMMlokPJuT9UfGgwJF4ojCcps1lbtIIgOM4NqGAF7Nw0

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: aluno; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.aluno (
    id bigint NOT NULL,
    numero_processo character varying(40) NOT NULL,
    nome character varying(120) NOT NULL,
    turma_id bigint,
    ativo boolean DEFAULT true NOT NULL,
    data_nascimento date
);


--
-- Name: aluno_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.aluno_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: aluno_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.aluno_id_seq OWNED BY public.aluno.id;


--
-- Name: medida; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.medida (
    id bigint NOT NULL,
    ocorrencia_id bigint NOT NULL,
    aluno_id bigint NOT NULL,
    tipo_medida_id bigint NOT NULL,
    responsavel_id bigint NOT NULL,
    alterado_por bigint,
    estado character varying(20) DEFAULT 'pendente'::character varying NOT NULL,
    data_limite date,
    observacoes text,
    atualizado_em timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    descricao text,
    data_inicio date,
    CONSTRAINT medida_estado_check CHECK (((estado)::text = ANY ((ARRAY['pendente'::character varying, 'cumprida'::character varying, 'nao_cumprida'::character varying])::text[])))
);


--
-- Name: medida_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.medida_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: medida_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.medida_id_seq OWNED BY public.medida.id;


--
-- Name: ocorrencia; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.ocorrencia (
    id bigint NOT NULL,
    tipo_ocorrencia_id bigint NOT NULL,
    gravidade character varying(20) NOT NULL,
    descricao text NOT NULL,
    registado_por bigint,
    alterado_por bigint,
    ocorrido_em timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    alterado_em timestamp without time zone,
    local character varying(150),
    CONSTRAINT ocorrencia_gravidade_check CHECK (((gravidade)::text = ANY ((ARRAY['leve'::character varying, 'grave'::character varying, 'muito grave'::character varying])::text[])))
);


--
-- Name: ocorrencia_aluno; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.ocorrencia_aluno (
    id bigint NOT NULL,
    ocorrencia_id bigint NOT NULL,
    aluno_id bigint NOT NULL,
    papel character varying(20) NOT NULL,
    CONSTRAINT ocorrencia_aluno_papel_check CHECK (((papel)::text = ANY ((ARRAY['autor'::character varying, 'vitima'::character varying, 'testemunha'::character varying])::text[])))
);


--
-- Name: ocorrencia_aluno_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.ocorrencia_aluno_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: ocorrencia_aluno_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.ocorrencia_aluno_id_seq OWNED BY public.ocorrencia_aluno.id;


--
-- Name: ocorrencia_externo; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.ocorrencia_externo (
    id bigint NOT NULL,
    ocorrencia_id bigint NOT NULL,
    nome character varying(120) NOT NULL,
    papel character varying(20) NOT NULL,
    observacoes text,
    contacto character varying(100),
    CONSTRAINT ocorrencia_externo_papel_check CHECK (((papel)::text = ANY ((ARRAY['interveniente'::character varying, 'testemunha'::character varying])::text[])))
);


--
-- Name: ocorrencia_externo_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.ocorrencia_externo_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: ocorrencia_externo_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.ocorrencia_externo_id_seq OWNED BY public.ocorrencia_externo.id;


--
-- Name: ocorrencia_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.ocorrencia_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: ocorrencia_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.ocorrencia_id_seq OWNED BY public.ocorrencia.id;


--
-- Name: perfil; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.perfil (
    id bigint NOT NULL,
    nome character varying(60) NOT NULL
);


--
-- Name: perfil_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.perfil_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: perfil_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.perfil_id_seq OWNED BY public.perfil.id;


--
-- Name: tipo_medida; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.tipo_medida (
    id bigint NOT NULL,
    nome character varying(120) NOT NULL,
    apoio boolean DEFAULT false NOT NULL,
    ativo boolean DEFAULT true NOT NULL
);


--
-- Name: tipo_medida_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.tipo_medida_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: tipo_medida_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.tipo_medida_id_seq OWNED BY public.tipo_medida.id;


--
-- Name: tipo_ocorrencia; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.tipo_ocorrencia (
    id bigint NOT NULL,
    nome character varying(120) NOT NULL,
    ativo boolean DEFAULT true NOT NULL
);


--
-- Name: tipo_ocorrencia_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.tipo_ocorrencia_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: tipo_ocorrencia_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.tipo_ocorrencia_id_seq OWNED BY public.tipo_ocorrencia.id;


--
-- Name: turma; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.turma (
    id bigint NOT NULL,
    codigo character varying(40) NOT NULL,
    nome character varying(120) NOT NULL,
    ano_letivo character varying(20) NOT NULL,
    ativa boolean DEFAULT true NOT NULL,
    curso character varying(100),
    classe character varying(40),
    turno character varying(30)
);


--
-- Name: turma_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.turma_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: turma_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.turma_id_seq OWNED BY public.turma.id;


--
-- Name: utilizador; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.utilizador (
    id bigint NOT NULL,
    nome character varying(120) NOT NULL,
    email character varying(150) NOT NULL,
    password_hash character varying(255) NOT NULL,
    perfil_id bigint NOT NULL,
    ativo boolean DEFAULT true NOT NULL,
    atualizado_em timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


--
-- Name: utilizador_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.utilizador_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: utilizador_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.utilizador_id_seq OWNED BY public.utilizador.id;


--
-- Name: aluno id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.aluno ALTER COLUMN id SET DEFAULT nextval('public.aluno_id_seq'::regclass);


--
-- Name: medida id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida ALTER COLUMN id SET DEFAULT nextval('public.medida_id_seq'::regclass);


--
-- Name: ocorrencia id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia ALTER COLUMN id SET DEFAULT nextval('public.ocorrencia_id_seq'::regclass);


--
-- Name: ocorrencia_aluno id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_aluno ALTER COLUMN id SET DEFAULT nextval('public.ocorrencia_aluno_id_seq'::regclass);


--
-- Name: ocorrencia_externo id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_externo ALTER COLUMN id SET DEFAULT nextval('public.ocorrencia_externo_id_seq'::regclass);


--
-- Name: perfil id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.perfil ALTER COLUMN id SET DEFAULT nextval('public.perfil_id_seq'::regclass);


--
-- Name: tipo_medida id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.tipo_medida ALTER COLUMN id SET DEFAULT nextval('public.tipo_medida_id_seq'::regclass);


--
-- Name: tipo_ocorrencia id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.tipo_ocorrencia ALTER COLUMN id SET DEFAULT nextval('public.tipo_ocorrencia_id_seq'::regclass);


--
-- Name: turma id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.turma ALTER COLUMN id SET DEFAULT nextval('public.turma_id_seq'::regclass);


--
-- Name: utilizador id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.utilizador ALTER COLUMN id SET DEFAULT nextval('public.utilizador_id_seq'::regclass);


--
-- Name: aluno aluno_numero_processo_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_numero_processo_key UNIQUE (numero_processo);


--
-- Name: aluno aluno_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_pkey PRIMARY KEY (id);


--
-- Name: medida medida_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida
    ADD CONSTRAINT medida_pkey PRIMARY KEY (id);


--
-- Name: ocorrencia_aluno ocorrencia_aluno_ocorrencia_id_aluno_id_papel_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_aluno
    ADD CONSTRAINT ocorrencia_aluno_ocorrencia_id_aluno_id_papel_key UNIQUE (ocorrencia_id, aluno_id, papel);


--
-- Name: ocorrencia_aluno ocorrencia_aluno_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_aluno
    ADD CONSTRAINT ocorrencia_aluno_pkey PRIMARY KEY (id);


--
-- Name: ocorrencia_externo ocorrencia_externo_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_externo
    ADD CONSTRAINT ocorrencia_externo_pkey PRIMARY KEY (id);


--
-- Name: ocorrencia ocorrencia_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia
    ADD CONSTRAINT ocorrencia_pkey PRIMARY KEY (id);


--
-- Name: perfil perfil_nome_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.perfil
    ADD CONSTRAINT perfil_nome_key UNIQUE (nome);


--
-- Name: perfil perfil_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.perfil
    ADD CONSTRAINT perfil_pkey PRIMARY KEY (id);


--
-- Name: tipo_medida tipo_medida_nome_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.tipo_medida
    ADD CONSTRAINT tipo_medida_nome_key UNIQUE (nome);


--
-- Name: tipo_medida tipo_medida_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.tipo_medida
    ADD CONSTRAINT tipo_medida_pkey PRIMARY KEY (id);


--
-- Name: tipo_ocorrencia tipo_ocorrencia_nome_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.tipo_ocorrencia
    ADD CONSTRAINT tipo_ocorrencia_nome_key UNIQUE (nome);


--
-- Name: tipo_ocorrencia tipo_ocorrencia_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.tipo_ocorrencia
    ADD CONSTRAINT tipo_ocorrencia_pkey PRIMARY KEY (id);


--
-- Name: turma turma_codigo_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.turma
    ADD CONSTRAINT turma_codigo_key UNIQUE (codigo);


--
-- Name: turma turma_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.turma
    ADD CONSTRAINT turma_pkey PRIMARY KEY (id);


--
-- Name: utilizador utilizador_email_key; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.utilizador
    ADD CONSTRAINT utilizador_email_key UNIQUE (email);


--
-- Name: utilizador utilizador_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.utilizador
    ADD CONSTRAINT utilizador_pkey PRIMARY KEY (id);


--
-- Name: aluno aluno_turma_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_turma_id_fkey FOREIGN KEY (turma_id) REFERENCES public.turma(id) ON DELETE SET NULL;


--
-- Name: medida medida_alterado_por_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida
    ADD CONSTRAINT medida_alterado_por_fkey FOREIGN KEY (alterado_por) REFERENCES public.utilizador(id);


--
-- Name: medida medida_aluno_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida
    ADD CONSTRAINT medida_aluno_id_fkey FOREIGN KEY (aluno_id) REFERENCES public.aluno(id) ON DELETE CASCADE;


--
-- Name: medida medida_ocorrencia_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida
    ADD CONSTRAINT medida_ocorrencia_id_fkey FOREIGN KEY (ocorrencia_id) REFERENCES public.ocorrencia(id) ON DELETE CASCADE;


--
-- Name: medida medida_responsavel_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida
    ADD CONSTRAINT medida_responsavel_id_fkey FOREIGN KEY (responsavel_id) REFERENCES public.utilizador(id);


--
-- Name: medida medida_tipo_medida_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.medida
    ADD CONSTRAINT medida_tipo_medida_id_fkey FOREIGN KEY (tipo_medida_id) REFERENCES public.tipo_medida(id);


--
-- Name: ocorrencia ocorrencia_alterado_por_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia
    ADD CONSTRAINT ocorrencia_alterado_por_fkey FOREIGN KEY (alterado_por) REFERENCES public.utilizador(id);


--
-- Name: ocorrencia_aluno ocorrencia_aluno_aluno_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_aluno
    ADD CONSTRAINT ocorrencia_aluno_aluno_id_fkey FOREIGN KEY (aluno_id) REFERENCES public.aluno(id) ON DELETE CASCADE;


--
-- Name: ocorrencia_aluno ocorrencia_aluno_ocorrencia_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_aluno
    ADD CONSTRAINT ocorrencia_aluno_ocorrencia_id_fkey FOREIGN KEY (ocorrencia_id) REFERENCES public.ocorrencia(id) ON DELETE CASCADE;


--
-- Name: ocorrencia_externo ocorrencia_externo_ocorrencia_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia_externo
    ADD CONSTRAINT ocorrencia_externo_ocorrencia_id_fkey FOREIGN KEY (ocorrencia_id) REFERENCES public.ocorrencia(id) ON DELETE CASCADE;


--
-- Name: ocorrencia ocorrencia_registado_por_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia
    ADD CONSTRAINT ocorrencia_registado_por_fkey FOREIGN KEY (registado_por) REFERENCES public.utilizador(id);


--
-- Name: ocorrencia ocorrencia_tipo_ocorrencia_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.ocorrencia
    ADD CONSTRAINT ocorrencia_tipo_ocorrencia_id_fkey FOREIGN KEY (tipo_ocorrencia_id) REFERENCES public.tipo_ocorrencia(id);


--
-- Name: utilizador utilizador_perfil_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.utilizador
    ADD CONSTRAINT utilizador_perfil_id_fkey FOREIGN KEY (perfil_id) REFERENCES public.perfil(id);


--
-- PostgreSQL database dump complete
--

\unrestrict 7whAHQmgleB5Isax5TjQMMlokPJuT9UfGgwJF4ojCcps1lbtIIgOM4NqGAF7Nw0


-- Dados iniciais de referencia (idempotentes)
--
-- PostgreSQL database dump
--

\restrict 0v9iH5K35N3N32Aebda9uVlOGBroj5jphe9jJsOZG3nxOk3oKW3p5xXvJaltc9y

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: perfil; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.perfil VALUES (1, 'ADMINISTRADOR') ON CONFLICT DO NOTHING;
INSERT INTO public.perfil VALUES (2, 'COORDENADOR') ON CONFLICT DO NOTHING;
INSERT INTO public.perfil VALUES (3, 'Diretor de Turma') ON CONFLICT DO NOTHING;


--
-- Data for Name: tipo_medida; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.tipo_medida VALUES (1, 'Encaminhamento', true, true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_medida VALUES (2, 'Acompanhamento pedagogico', true, true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_medida (id, nome, apoio, ativo) VALUES (3, 'Advertência verbal', false, true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_medida (id, nome, apoio, ativo) VALUES (4, 'Advertência escrita', false, true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_medida (id, nome, apoio, ativo) VALUES (5, 'Tarefa educativa', false, true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_medida (id, nome, apoio, ativo) VALUES (6, 'Suspensão', false, true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_medida (id, nome, apoio, ativo) VALUES (7, 'Outra', false, true) ON CONFLICT DO NOTHING;


--
-- Data for Name: tipo_ocorrencia; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.tipo_ocorrencia VALUES (1, 'Indisciplina na sala', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (2, 'Desrespeito a professor ou funcionário', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (3, 'Agressão física', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (4, 'Agressão verbal ou ameaça', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (5, 'Dano ao património escolar', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (6, 'Posse de objecto proibido', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (7, 'Outra', true) ON CONFLICT DO NOTHING;
INSERT INTO public.tipo_ocorrencia VALUES (8, 'Atraso reiterado', true) ON CONFLICT DO NOTHING;


--
-- Name: perfil_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.perfil_id_seq', 3, true);


--
-- Name: tipo_medida_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.tipo_medida_id_seq', 7, true);


--
-- Name: tipo_ocorrencia_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.tipo_ocorrencia_id_seq', 8, true);


--
-- PostgreSQL database dump complete
--

\unrestrict 0v9iH5K35N3N32Aebda9uVlOGBroj5jphe9jJsOZG3nxOk3oKW3p5xXvJaltc9y

