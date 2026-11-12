package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
