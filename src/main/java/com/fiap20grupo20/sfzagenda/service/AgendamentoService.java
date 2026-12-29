package com.fiap20grupo20.sfzagenda.service;

import com.fiap20grupo20.sfzagenda.dto.CriarAgendamentoRequest;
import com.fiap20grupo20.sfzagenda.model.Agendamento;
import com.fiap20grupo20.sfzagenda.model.StatusAgendamento;
import com.fiap20grupo20.sfzagenda.repository.AgendamentoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;

    public AgendamentoService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public Agendamento criar(CriarAgendamentoRequest request) {
        return repository.salvar(Agendamento.criar(
                request.nomePaciente(),
                request.especialidade(),
                request.dataHora()));
    }

    public List<Agendamento> listarTodos() {
        return repository.listarTodos();
    }

    public Agendamento buscarPorId(UUID id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agendamento não encontrado"));
    }

    public Agendamento cancelar(UUID id) {
        Agendamento agendamento = buscarPorId(id);
        if (agendamento.status() == StatusAgendamento.CANCELADO) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Agendamento já cancelado");
        }
        return repository.salvar(agendamento.cancelar());
    }
}

