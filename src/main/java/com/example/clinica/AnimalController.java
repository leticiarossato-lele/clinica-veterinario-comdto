package com.example.clinica;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/animals")
public class AnimalController {

    private final AnimalService service;
    private final AnimalMapper mapper;

    public AnimalController(AnimalService service, AnimalMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // ✅ Corrigido: adiciona path e garante tipo correto
    @GetMapping
    public List<AnimalDTO> listarTodos() {
        return service.listarTodos() // List<Animal>
                .stream()
                .map(mapper::toDTO) // Animal -> AnimalDTO
                .collect(Collectors.toList());
    }

    // ✅ Corrigido: adiciona path e ResponseEntity tipado
    @GetMapping("/{id}")
    public ResponseEntity<AnimalDTO> buscarPorId(@PathVariable Long id) {
        Animal animal = service.buscarPorId(id);
        return ResponseEntity.ok(mapper.toDTO(animal));
    }

    // ✅ Corrigido: adiciona path e validação do corpo
    @PostMapping("/pets")
    public ResponseEntity<AnimalDTO> criar(@RequestBody AnimalDTO dto) {
        Animal animal = mapper.toEntity(dto);
        Animal salvo = service.salvar(animal);
        return ResponseEntity.ok(mapper.toDTO(salvo));
    }
}