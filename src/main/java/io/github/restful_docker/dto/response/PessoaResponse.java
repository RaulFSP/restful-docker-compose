/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package io.github.restful_docker.dto.response;

import io.github.restful_docker.model.Pessoa;

/**
 *
 * @author usuario
 */
public record PessoaResponse(Long id, String nome) {

    public static PessoaResponse fromEntity(Pessoa pessoa) {
        return new PessoaResponse(pessoa.getId(), pessoa.getNome());
    }
}
