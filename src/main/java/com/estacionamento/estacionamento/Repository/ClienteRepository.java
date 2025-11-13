package com.estacionamento.estacionamento.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.estacionamento.estacionamento.Entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
