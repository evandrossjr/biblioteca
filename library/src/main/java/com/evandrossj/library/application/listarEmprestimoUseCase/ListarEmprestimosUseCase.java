package com.evandrossj.library.application.listarEmprestimoUseCase;

import com.evandrossj.library.domain.usuario.UsuarioId;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class ListarEmprestimosUseCase {

    private final IEmprestimoLivroRepository emprestimoLivroRepository;


    public ListarEmprestimosUseCase(IEmprestimoLivroRepository emprestimoLivroRepository) {
        this.emprestimoLivroRepository = emprestimoLivroRepository;
    }

    public List<ListarEmprestimosOutputDTO> executar(String usuarioId) {
        List<EmprestimoLivro> emprestimos = (usuarioId == null || usuarioId.isBlank())
                ? emprestimoLivroRepository.listarTodosEmprestimosLivros()
                : emprestimoLivroRepository.listarEmprestimosLivrosUsuarioId(UsuarioId.fromString(usuarioId));

        return emprestimos.stream()
                .sorted(Comparator.comparing(EmprestimoLivro::getDataEmprestimo).reversed())
                .map(e -> new ListarEmprestimosOutputDTO(
                        e.getId().value().toString(),
                        e.getLivro().getId().value().toString(),
                        e.getLivro().getTitulo(),
                        e.getUsuario().getId().value().toString(),
                        e.getUsuario().getNome(),
                        e.getDataEmprestimo(),
                        e.getDataVencimento(),
                        e.getDataDevolucao(),
                        e.getStatus().toString(),
                        e.estaAtrasado(),
                        e.obterDiasAtrasado(),
                        e.calcularValorMulta(),
                        e.getQuantidadeRenovacoes()
                        ))
                .toList();
    }
}
