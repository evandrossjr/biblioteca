package com.evandrossj.library.application.listarLivrosUseCase;


import com.evandrossj.library.domain.livro.ILivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarLivrosUseCase {

    private final ILivroRepository livroRepository;


    public ListarLivrosUseCase(ILivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<ListarLivroOutputDTO> executar(){
        return livroRepository.listarTodosLivros().stream()
                .map(livro -> new ListarLivroOutputDTO(
                        livro.getId().value().toString(),
                        livro.getTitulo(),
                        livro.getAutor(),
                        livro.getEstoqueDisponivel(),
                        livro.getEstoqueTotal()
                )).toList();

    }

}
