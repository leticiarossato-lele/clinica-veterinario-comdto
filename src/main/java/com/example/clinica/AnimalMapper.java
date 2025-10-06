package com.example.clinica;


import org.springframework.stereotype.Component;

@Component
public class AnimalMapper {

    public AnimalDTO toDTO(Animal animal) {
        AnimalDTO dto = new AnimalDTO();
        dto.setId(animal.getId());
        dto.setNome(animal.getNome());
        dto.setEspecie(animal.getEspecie());
        dto.setIdade(animal.getIdade());
        dto.setDoente(animal.isDoente());
        return dto;
    }

    public Animal toEntity(AnimalDTO dto) {
        Animal animal = new Animal();
        animal.setId(dto.getId());
        animal.setNome(dto.getNome());
        animal.setEspecie(dto.getEspecie());
        animal.setIdade(dto.getIdade());
        animal.setDoente(dto.isDoente());
        return animal;
    }
}

