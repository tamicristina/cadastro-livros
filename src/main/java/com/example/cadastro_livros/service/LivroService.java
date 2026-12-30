package com.example.cadastro_livros.service;
import com.example.cadastro_livros.model.Livro;
import com.example.cadastro_livros.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro cadastrar(Livro livro) {
        return this.livroRepository.save(livro);
    }

    public List<Livro> listarTodos() {
        return this.livroRepository.findAll();
    }

    ;
}
