package com.example.projeto.campeonato.volei.controller;

import com.example.projeto.campeonato.volei.domain.Jogador;
import com.example.projeto.campeonato.volei.dto.CadastroJogadorDto;
import com.example.projeto.campeonato.volei.exception.EntidadeNaoEncontradaException;
import com.example.projeto.campeonato.volei.repository.JogadorRepository;
import com.example.projeto.campeonato.volei.service.JogadorService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class JogadorControllerTest {

    @Autowired
    private MockMvc mvc;

    @Mock
    private JogadorRepository repository;

    @Mock
    private JogadorService service;

    @Test
    void deveriaRetornar400AoCadastrarJogador() throws Exception {
        String json = "{}";

        var response = mvc.perform(
                post("/jogadores")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        Assertions.assertEquals(400, response.getStatus());
    }

    @Test
    void deveriaRetornar200AoCadastrarJogador() throws Exception {
        String json = """
                    {
                        "nome": "Serginho",
                        "idade": 50,
                        "posicao": "Líbero",
                        "altura": 185,
                        "valorCompra":90000.00
                    }
                """;

        var response = mvc.perform(
                post("/jogadores")
                        .content(json)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        Assertions.assertEquals(200, response.getStatus());
    }

    @Test
    void deveriaRetornar400AoAtualizarJogador() throws Exception {
        String json = "{}";

        var response = mvc.perform(
                put("/jogadores")
                        .content(json)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        Assertions.assertEquals(400, response.getStatus());
    }

    @Test
    void deveriaRetornar200AoAtualizarJogador() throws Exception {
        String json = """
                    {
                        "id":19,
                        "nome": "Rafael",
                        "idade": 29,
                        "posicao": "Levantador",
                        "altura": "195",
                        "valorCompra":150000.00
                    }
                """;

        var response = mvc.perform(
                put("/jogadores")
                        .content(json)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        Assertions.assertEquals(200, response.getStatus());
    }

    @Test
    void deveriaRetornar400AoDeletarJogador() throws Exception {
        Mockito.doThrow(new EntidadeNaoEncontradaException("Jogador não encontrado"))
                .when(service).deletar(10);

        var response = mvc.perform(
                delete("/jogadores/10")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        Assertions.assertEquals(400, response.getStatus());
        Assertions.assertTrue(response.getContentAsString().contains("Jogador não encontrado"));
    }

}