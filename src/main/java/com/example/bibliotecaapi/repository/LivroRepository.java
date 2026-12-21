package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.Livro;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro,Long>{
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT l FROM Livro l WHERE l.id = :id")
    Optional<Livro> buscarPorIdComBloqueio(@Param("id") Long id);

    boolean existsByIsbn(String isbn);

    List<Livro>findByAtivoTrue();

    Optional<Livro>findByIdAndAtivoTrue(Long id);
}
