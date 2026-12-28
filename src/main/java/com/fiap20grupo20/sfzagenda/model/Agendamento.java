package com.fiap20grupo20.sfzagenda.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Agendamento(
        UUID id,
        String nomePaciente,
        String especialidade,
        LocalDateTime dataHora,
        StatusAgendamento status) {

    public static Agendamento criar(String nomePaciente, String especialidade, LocalDateTime dataHora) {
        return new Agendamento(UUID.randomUUID(), nomePaciente, especialidade, dataHora, StatusAgendamento.AGENDADO);
    }

    public Agendamento cancelar() {
        return new Agendamento(id, nomePaciente, especialidade, dataHora, StatusAgendamento.CANCELADO);
    }
}

