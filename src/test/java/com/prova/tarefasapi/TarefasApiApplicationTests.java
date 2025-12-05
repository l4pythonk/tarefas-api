package com.prova.tarefasapi;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TarefasApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private static Long tarefaId;

    @Test
    @Order(1)
    void deveCriarTarefa() throws Exception {
        Map<String, Object> payload = new HashMap<>();
        payload.put("nome", "Trabalho de BD");
        payload.put("dataEntrega", LocalDate.now().plusDays(7).toString());
        payload.put("responsavel", "Fulano");

        ResultActions result = mockMvc.perform(post("/api/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Trabalho de BD"));

        String response = result.andReturn().getResponse().getContentAsString();
        Map<String, Object> body = objectMapper.readValue(response, new TypeReference<Map<String, Object>>() {});
        tarefaId = ((Number) body.get("id")).longValue();
        assertThat(tarefaId).isNotNull();
    }

    @Test
    @Order(2)
    void deveListarTarefasIncluindoCriada() throws Exception {
        ResultActions result = mockMvc.perform(get("/api/tarefas")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());

        String response = result.andReturn().getResponse().getContentAsString();
        List<Map<String, Object>> tarefas = objectMapper.readValue(response, new TypeReference<List<Map<String, Object>>>() {});
        assertThat(tarefas)
                .anySatisfy(t -> assertThat(((Number) t.get("id")).longValue()).isEqualTo(tarefaId));
    }

    @Test
    @Order(3)
    void deveAtualizarTarefa() throws Exception {
        Map<String, Object> payload = new HashMap<>();
        payload.put("nome", "Trabalho de BD atualizado");
        payload.put("dataEntrega", LocalDate.now().plusDays(10).toString());
        payload.put("responsavel", "Beltrano");

        mockMvc.perform(put("/api/tarefas/{id}", tarefaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Trabalho de BD atualizado"))
                .andExpect(jsonPath("$.responsavel").value("Beltrano"));
    }

    @Test
    @Order(4)
    void deveRemoverTarefa() throws Exception {
        mockMvc.perform(delete("/api/tarefas/{id}", tarefaId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/tarefas/{id}", tarefaId))
                .andExpect(status().isNotFound());
    }
}
