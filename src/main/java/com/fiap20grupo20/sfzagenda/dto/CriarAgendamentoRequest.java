package com.fiap20grupo20.sfzagenda.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CriarAgendamentoRequest(
        @NotBlank String nomePaciente,
        @NotBlank String especialidade,
        @NotNull @Future LocalDateTime dataHora) {
}

