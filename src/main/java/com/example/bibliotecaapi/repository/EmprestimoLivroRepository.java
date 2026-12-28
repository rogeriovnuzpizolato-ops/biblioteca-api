package com.example.bibliotecaapi.repository;

import com.example.bibliotecaapi.model.EmprestimoLivro;
import com.example.bibliotecaapi.model.StatusEntrega;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmprestimoLivroRepository extends JpaRepository<EmprestimoLivro, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT el FROM EmprestimoLivro el WHERE el.id = :id")
    Optional<EmprestimoLivro> buscarPorIdComBloqueio(@Param("id")Long id);

    List<EmprestimoLivro> findByEmprestimoId(Long emprestimoId);

    @EntityGraph(attributePaths = "livro")
    List<EmprestimoLivro> findByEmprestimoIdIn(List<Long> emprestimoIds);

    boolean existsByLivroIdAndStatusEntrega(Long livroId, StatusEntrega status);

}
