/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package io.github.restful_docker.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import io.github.restful_docker.model.Pessoa;

/**
 *
 * @author usuario
 */
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

    Page<Pessoa> findByNome(String nome, Pageable pageable);

    void deleteAllByNome(String nome);
}
