package com.projeto.sistema.repository;

import com.projeto.sistema.model.Cliente;
import com.projeto.sistema.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
