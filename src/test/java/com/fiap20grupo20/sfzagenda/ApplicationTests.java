package com.fiap20grupo20.sfzagenda;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void createsAndCancelsAppointment() throws Exception {
        MvcResult creation = mockMvc.perform(post("/api/agendamentos")
                        .contentType("application/json")
                        .content("""
                                {
                                  "nomePaciente": "Maria Silva",
                                  "especialidade": "Cardiologia",
                                  "dataHora": "2030-05-20T14:30:00"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("AGENDADO"))
                .andReturn();

        JsonNode response = objectMapper.readTree(creation.getResponse().getContentAsString());
        String id = response.get("id").asText();

        mockMvc.perform(post("/api/agendamentos/{id}/cancelamento", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELADO"));

        mockMvc.perform(post("/api/agendamentos/{id}/cancelamento", id))
                .andExpect(status().isConflict());
    }

    @Test
    void rejectsPastAppointmentDate() throws Exception {
        mockMvc.perform(post("/api/agendamentos")
                        .contentType("application/json")
                        .content("""
                                {
                                  "nomePaciente": "Maria Silva",
                                  "especialidade": "Cardiologia",
                                  "dataHora": "2020-05-20T14:30:00"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsNotFoundForUnknownAppointment() throws Exception {
        mockMvc.perform(get("/api/agendamentos/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }
}

