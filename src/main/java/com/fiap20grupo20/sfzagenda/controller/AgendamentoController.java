package com.fiap20grupo20.sfzagenda.controller;

import com.fiap20grupo20.sfzagenda.dto.CriarAgendamentoRequest;
import com.fiap20grupo20.sfzagenda.model.Agendamento;
import com.fiap20grupo20.sfzagenda.service.AgendamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Agendamento> criar(@Valid @RequestBody CriarAgendamentoRequest request) {
        Agendamento agendamento = service.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(agendamento.id())
                .toUri();
        return ResponseEntity.created(location).body(agendamento);
    }

    @GetMapping
    public List<Agendamento> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Agendamento buscarPorId(@PathVariable UUID id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/{id}/cancelamento")
    public Agendamento cancelar(@PathVariable UUID id) {
        return service.cancelar(id);
    }
}

