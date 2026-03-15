/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package io.github.restful_docker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author usuario
 */
public record PessoaRequest(
        @NotBlank(message = "O nome não pode estar vazio")
        @Size(min = 2, message = "O nome não pode ter menos de 2 letras")
        String nome) {

}
