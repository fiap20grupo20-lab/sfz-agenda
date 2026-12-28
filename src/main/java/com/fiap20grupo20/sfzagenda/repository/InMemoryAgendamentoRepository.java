package com.fiap20grupo20.sfzagenda.repository;

import com.fiap20grupo20.sfzagenda.model.Agendamento;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryAgendamentoRepository implements AgendamentoRepository {

    private final ConcurrentMap<UUID, Agendamento> agendamentos = new ConcurrentHashMap<>();

    @Override
    public Agendamento salvar(Agendamento agendamento) {
        agendamentos.put(agendamento.id(), agendamento);
        return agendamento;
    }

    @Override
    public Optional<Agendamento> buscarPorId(UUID id) {
        return Optional.ofNullable(agendamentos.get(id));
    }

    @Override
    public List<Agendamento> listarTodos() {
        return List.copyOf(agendamentos.values());
    }
}

