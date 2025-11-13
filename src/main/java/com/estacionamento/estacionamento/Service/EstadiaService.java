package com.estacionamento.estacionamento.Service;

import org.springframework.stereotype.Service;

import com.estacionamento.estacionamento.Entity.Estadia;
import com.estacionamento.estacionamento.Repository.EstadiaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EstadiaService {

    private final EstadiaRepository estadiaRepository;

    public EstadiaService(EstadiaRepository estadiaRepository) {
        this.estadiaRepository = estadiaRepository;
    }

    public Estadia salvar(Estadia estadia) {
        return estadiaRepository.save(estadia);
    }

    public List<Estadia> listarTodas() {
        return estadiaRepository.findAll();
    }

    public Optional<Estadia> buscarPorId(Long id) {
        return estadiaRepository.findById(id);
    }

    public Estadia atualizar(Long id, Estadia estadiaAtualizada) {
        return estadiaRepository.findById(id)
                .map(estadia -> {
                    estadia.setDataEntrada(estadiaAtualizada.getDataEntrada());
                    estadia.setDataSaida(estadiaAtualizada.getDataSaida());
                    estadia.setValorPagar(estadiaAtualizada.getValorPagar());
                    estadia.setVeiculo(estadiaAtualizada.getVeiculo());
                    return estadiaRepository.save(estadia);
                })
                .orElseThrow(() -> new RuntimeException("Estadia não encontrada"));
    }

    public void deletar(Long id) {
        estadiaRepository.deleteById(id);
    }
}
