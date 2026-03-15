/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.restful_docker.controller;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.restful_docker.dto.request.PessoaRequest;
import io.github.restful_docker.dto.response.PessoaResponse;
import io.github.restful_docker.service.PessoaService;
import jakarta.validation.Valid;

/**
 *
 * @author usuario
 */
@RestController
@RequestMapping(value = "/pessoas")
public class PessoaController {

    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @GetMapping
    public ResponseEntity<Page<PessoaResponse>> listPessoas(@PageableDefault Pageable pageable) {
        var resp = pessoaService.getPessoas(pageable);
        return ResponseEntity.ok(resp);
    }

    @PostMapping
    public ResponseEntity<PessoaResponse> createPessoa(@Valid @RequestBody PessoaRequest request) {
        var resp = pessoaService.createPessoa(request);
        URI location = URI.create("/usuarios/" + resp.id());
        return ResponseEntity.created(location).body(resp);
    }

    @PutMapping("/{nome}")
    public ResponseEntity<Page<PessoaResponse>> updatePessoa(@PathVariable String nome, @RequestBody PessoaRequest request, @PageableDefault Pageable pageable) {
        var resp = pessoaService.updatePessoa(nome, request, pageable);
        return ResponseEntity.accepted().body(resp);
    }

    @DeleteMapping("/{nome}")
    public ResponseEntity<Void> deletePessoa(@PathVariable String nome) {
        pessoaService.deletePessoa(nome);
        return ResponseEntity.ok().build();
    }
}
