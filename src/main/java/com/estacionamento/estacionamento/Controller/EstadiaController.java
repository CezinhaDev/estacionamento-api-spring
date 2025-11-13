package com.estacionamento.estacionamento.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estacionamento.estacionamento.Entity.Estadia;
import com.estacionamento.estacionamento.Service.EstadiaService;

import java.util.List;

@RestController
@RequestMapping("/estadias")
public class EstadiaController {

    private final EstadiaService estadiaService;

    @GetMapping("/teste")
    public String teste() {
        return "API funcionando!";
    }

    public EstadiaController(EstadiaService estadiaService) {
        this.estadiaService = estadiaService;
    }

    // Criar nova estadia
    @PostMapping
    public ResponseEntity<Estadia> criarEstadia(@RequestBody Estadia estadia) {
        Estadia novaEstadia = estadiaService.salvar(estadia);
        return ResponseEntity.ok(novaEstadia);
    }

    // Listar todas
    @GetMapping
    public ResponseEntity<List<Estadia>> listarTodas() {
        return ResponseEntity.ok(estadiaService.listarTodas());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estadia> buscarPorId(@PathVariable Long id) {
        return estadiaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Estadia> atualizar(@PathVariable Long id, @RequestBody Estadia estadia) {
        return ResponseEntity.ok(estadiaService.atualizar(id, estadia));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        estadiaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
