package com.example.clinica;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByEspecieIgnoreCase(String especie);
    List<Animal> findByIdadeGreaterThan(int idade);
}
