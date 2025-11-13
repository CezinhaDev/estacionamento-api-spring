package com.estacionamento.estacionamento.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estacionamento.estacionamento.Entity.Estadia;

@Repository
public interface EstadiaRepository extends JpaRepository<Estadia, Long> {
}
