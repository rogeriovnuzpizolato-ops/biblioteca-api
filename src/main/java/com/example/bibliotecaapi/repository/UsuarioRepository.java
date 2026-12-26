package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository< Usuario, Long>{
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findAllByOrderNomeAsc();
    List<Usuario> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);
    List<Usuario> findAllByOrderByNomeAsc();
}
