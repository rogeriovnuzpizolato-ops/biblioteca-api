package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
    boolean existsByNumero(String numero);
}
