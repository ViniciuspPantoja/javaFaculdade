package com.facens.appaula01.service;

import com.facens.appaula01.model.Livro;
import com.facens.appaula01.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id).orElse(null);
    }

    public Livro criar(Livro livro) {
        if (livro.getEmprestado() == null) {
            livro.setEmprestado(false);
        }
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {
        Livro livro = livroRepository.findById(id).orElse(null);
        if (livro == null) {
            return null;
        }
        livro.setTitulo(livroAtualizado.getTitulo());
        livro.setAutor(livroAtualizado.getAutor());
        livro.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
        return livroRepository.save(livro);
    }

    public void excluir(Long id) {
        livroRepository.deleteById(id);
    }

    public Livro emprestar(Long id) {
        Livro livro = livroRepository.findById(id).orElse(null);
        if (livro == null) {
            return null;
        }
        if (Boolean.TRUE.equals(livro.getEmprestado())) {
            throw new IllegalStateException("Livro já está emprestado. Não é possível emprestar um livro já emprestado.");
        }
        livro.setEmprestado(true);
        return livroRepository.save(livro);
    }

    public Livro devolver(Long id) {
        Livro livro = livroRepository.findById(id).orElse(null);
        if (livro == null) {
            return null;
        }
        if (Boolean.FALSE.equals(livro.getEmprestado())) {
            throw new IllegalStateException("Livro não está emprestado. Não é possível devolver um livro que não foi emprestado.");
        }
        livro.setEmprestado(false);
        return livroRepository.save(livro);
    }
}
