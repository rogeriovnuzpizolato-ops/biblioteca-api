package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository< Usuario, Long>{
}
