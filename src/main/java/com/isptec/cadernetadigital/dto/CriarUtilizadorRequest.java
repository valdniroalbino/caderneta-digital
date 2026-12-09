package com.isptec.cadernetadigital.dto;

public record CriarUtilizadorRequest(
    String nome,
    String email,
    String password,
    Long perfilId
) {}
