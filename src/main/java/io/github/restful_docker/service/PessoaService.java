/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.restful_docker.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import io.github.restful_docker.dto.request.PessoaRequest;
import io.github.restful_docker.dto.response.PessoaResponse;
import io.github.restful_docker.model.Pessoa;
import io.github.restful_docker.repository.PessoaRepository;
import jakarta.transaction.Transactional;

/**
 *
 * @author usuario
 */
@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    @Transactional
    public PessoaResponse createPessoa(PessoaRequest request) {
        Pessoa pessoa = Pessoa.builder().nome(request.nome()).build();
        pessoaRepository.save(pessoa);
        return PessoaResponse.fromEntity(pessoa);
    }

    @Transactional
    public Page<PessoaResponse> updatePessoa(String nome, PessoaRequest request, Pageable pageable) {
        Page<Pessoa> pessoas = pessoaRepository.findByNome(nome, pageable);
        pessoas.forEach(p -> p.setNome(request.nome()));
        pessoaRepository.saveAll(pessoas);
        return pessoas.map(p -> PessoaResponse.fromEntity(p));
    }

    @Transactional
    public void deletePessoa(String nome) {
        pessoaRepository.deleteAllByNome(nome);
    }

    public Page<PessoaResponse> getPessoas(Pageable pageable) {
        return pessoaRepository.findAll(pageable).map(p -> PessoaResponse.fromEntity(p));
    }
}
