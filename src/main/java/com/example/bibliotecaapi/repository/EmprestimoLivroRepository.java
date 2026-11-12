package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.EmprestimoLivro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoLivroRepository extends JpaRepository<EmprestimoLivro, Long> {
}
