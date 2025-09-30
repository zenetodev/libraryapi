package io.github.zenetodev.libraryapi.services;

import org.springframework.stereotype.Service;

import io.github.zenetodev.libraryapi.model.Livro;
import io.github.zenetodev.libraryapi.repository.AutorRepository;
import io.github.zenetodev.libraryapi.repository.LivroRepository;

@Service
public class LivroService {
    
    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }
    
}
