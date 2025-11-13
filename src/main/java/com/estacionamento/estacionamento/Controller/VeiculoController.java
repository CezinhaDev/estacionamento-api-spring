package com.estacionamento.estacionamento.Controller;

import com.estacionamento.estacionamento.Entity.Veiculo;
import com.estacionamento.estacionamento.Repository.VeiculoRepository;
import com.estacionamento.estacionamento.Repository.ClienteRepository;
import com.estacionamento.estacionamento.Entity.Cliente;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoRepository veiculoRepository;
    private final ClienteRepository clienteRepository;

    public VeiculoController(VeiculoRepository veiculoRepository, ClienteRepository clienteRepository) {
        this.veiculoRepository = veiculoRepository;
        this.clienteRepository = clienteRepository;
    }

    @PostMapping
    public ResponseEntity<Veiculo> criar(@RequestBody Veiculo veiculo) {
        // Verifica se o cliente existe antes de salvar o veículo
        if (veiculo.getCliente() != null) {
            Optional<Cliente> clienteOpt = clienteRepository.findById(veiculo.getCliente().getId());
            if (clienteOpt.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            veiculo.setCliente(clienteOpt.get());
        }
        Veiculo novo = veiculoRepository.save(veiculo);
        return ResponseEntity.ok(novo);
    }

    @GetMapping
    public ResponseEntity<List<Veiculo>> listar() {
        return ResponseEntity.ok(veiculoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable Long id) {
        return veiculoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        veiculoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
