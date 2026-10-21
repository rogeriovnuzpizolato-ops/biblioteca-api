package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
