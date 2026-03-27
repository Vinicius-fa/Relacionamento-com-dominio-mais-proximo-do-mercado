package com.weg.mercado.repository;

import com.weg.mercado.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNomeContainingIgnoreCase(String nome);

    Optional<Produto> findByIdAndNome(Long id, String nome);

    List<Produto> findByCategoriaId(Long categoriaId);

    List<Produto> findByCategoriaNomeContainingIgnoreCase(String nome);
}
