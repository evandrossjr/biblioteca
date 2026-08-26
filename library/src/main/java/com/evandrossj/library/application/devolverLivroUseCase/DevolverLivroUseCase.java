package com.evandrossj.library.application.devolverLivroUseCase;

import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivroId;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import com.evandrossj.library.domain.livro.ILivroRepository;
import com.evandrossj.library.domain.livro.Livro;
import com.evandrossj.library.domain.multa.IMultaRepository;
import com.evandrossj.library.domain.multa.Multa;
import com.evandrossj.library.domain.multa.MultaId;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class DevolverLivroUseCase {

    private final IEmprestimoLivroRepository emprestimoLivroRepository;
    private final ILivroRepository livroRepository;
    private final IMultaRepository multaRepository;


    public DevolverLivroUseCase(IEmprestimoLivroRepository emprestimoLivroRepository, ILivroRepository livroRepository, IMultaRepository multaRepository) {
        this.emprestimoLivroRepository = emprestimoLivroRepository;
        this.livroRepository = livroRepository;
        this.multaRepository = multaRepository;
    }

    public DevolverLivroUseCaseOutputDto execcutar (DevolverLivroUseCaseInputDto input) {

        try {

            EmprestimoLivro emprestimoLivro = emprestimoLivroRepository.encontrarEmprestimoLivroPeloId(new EmprestimoLivroId(UUID.fromString(input.getEmprestimoLivroId())))
                    .orElseThrow(() -> new RuntimeException("Empréstimo não encontrado"));

            String menssagemMulta = "";
            if (emprestimoLivro.estaAtrasado()) {
                long diasAtrasado = emprestimoLivro.obterDiasAtrasado();
                BigDecimal valorMulta = BigDecimal.valueOf(diasAtrasado * 5.0);

                Multa multa = new Multa(
                        MultaId.generate(),
                        emprestimoLivro,
                        valorMulta
                );
                multaRepository.salvar(multa);
                menssagemMulta = "Multa de R$ " + valorMulta + " gerada. Dias em atraso: " + diasAtrasado;

            }

            Livro livro = livroRepository.encontrarLivroPeloId(emprestimoLivro.getLivro().getId())
                    .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

            livro.restoreStock();
            livroRepository.atualizarLivro(livro);

            emprestimoLivro.devolverLivro();
            emprestimoLivroRepository.atualizarEmprestimoLivro(emprestimoLivro);

            return new DevolverLivroUseCaseOutputDto(
                    emprestimoLivro.getId().value().toString(),
                    emprestimoLivro.getDataDevolucao(),
                    emprestimoLivro.getStatus().toString(),
                    menssagemMulta
            );

        } catch (RuntimeException e) {
            throw e;
        }
    }
}
