package com.example.clinica;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository repository;

    public AnimalService(AnimalRepository repository) {
        this.repository = repository;
    }

    public List<Animal> listarTodos() {
        return repository.findAll();
    }

    public Animal buscarPorId(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Animal salvar(Animal animal) {
        if (animal.getIdade() <= 5) {
            throw new IllegalArgumentException("Animal com idade menor ou igual a 5 não pode ser cadastrado.");
        }
        return repository.save(animal);
    }

    public Animal atualizar(Long id, Animal novoAnimal) {
        Animal existente = buscarPorId(id);
        existente.setNome(novoAnimal.getNome());
        existente.setEspecie(novoAnimal.getEspecie());
        existente.setIdade(novoAnimal.getIdade());
        existente.setDoente(novoAnimal.isDoente());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public List<Animal> buscarPorEspecie(String especie) {
        return repository.findByEspecieIgnoreCase(especie);
    }

    public List<Animal> buscarPorIdadeMaiorQue(int idade) {
        return repository.findByIdadeGreaterThan(idade);
    }
}
