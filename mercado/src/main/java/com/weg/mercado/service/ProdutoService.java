package com.weg.mercado.service;

import com.weg.mercado.dto.request.ProdutoRequestDto;
import com.weg.mercado.dto.response.ProdutoResponseDto;
import com.weg.mercado.mapper.ProdutoMapper;
import com.weg.mercado.model.Categoria;
import com.weg.mercado.model.Produto;
import com.weg.mercado.repository.ProdutoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProdutoService {

    private final ProdutoRepository repository;
    private final CategoriaService service;
    private final ProdutoMapper mapper;

    public ProdutoService(ProdutoRepository repository, CategoriaService service, ProdutoMapper mapper) {
        this.repository = repository;
        this.service = service;
        this.mapper = mapper;
    }

    public ProdutoResponseDto salvar(ProdutoRequestDto request) {

        Categoria categoria = service.buscarEntidadePorId(request.categoriaId());

        Produto produto = new Produto();
        produto.setNome(request.nome());
        produto.setValor(request.valor());
        produto.setCategoria(categoria);
        return mapper.toResponse(repository.save(produto));
    }

    public List<ProdutoResponseDto> listarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<ProdutoResponseDto> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProdutoResponseDto buscarPorIdENome(Long id, String nome) {
        Produto produto =  repository.findByIdAndNome(id, nome)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return mapper.toResponse(produto);
    }

    public List<ProdutoResponseDto> buscarPorCategoriaId(Long categoriaId) {
        return repository.findByCategoriaId(categoriaId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<ProdutoResponseDto> buscarPorNomeCategoria(String nome){
        return repository.findByCategoriaNomeContainingIgnoreCase(nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}