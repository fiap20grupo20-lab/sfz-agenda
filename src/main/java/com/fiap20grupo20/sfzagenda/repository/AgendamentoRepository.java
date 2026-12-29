package com.fiap20grupo20.sfzagenda.repository;

import com.fiap20grupo20.sfzagenda.model.Agendamento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AgendamentoRepository {

    Agendamento salvar(Agendamento agendamento);

    Optional<Agendamento> buscarPorId(UUID id);

    List<Agendamento> listarTodos();
}

