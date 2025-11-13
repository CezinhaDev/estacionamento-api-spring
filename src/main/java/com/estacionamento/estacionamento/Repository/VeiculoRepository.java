package com.estacionamento.estacionamento.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.estacionamento.estacionamento.Entity.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}
