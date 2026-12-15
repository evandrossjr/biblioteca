package com.evandrossj.library.application.calcularMultaUsecase;

import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivroId;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import com.evandrossj.library.domain.multa.IMultaRepository;
import com.evandrossj.library.domain.multa.Multa;
import com.evandrossj.library.domain.multa.MultaId;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class CalcularMultaUseCase {

    private final IEmprestimoLivroRepository emprestimoLivroRepository;
    private final IMultaRepository multaRepository;


    public CalcularMultaUseCase(IEmprestimoLivroRepository emprestimoLivroRepository, IMultaRepository multaRepository) {
        this.emprestimoLivroRepository = emprestimoLivroRepository;
        this.multaRepository = multaRepository;
    }

    private static final BigDecimal MULTA_DIARIA = BigDecimal.valueOf(5.0);

    public CalcularMultaOutputDto executar(CalcularMultaInputDto input){

        try{
            EmprestimoLivro emprestimoLivro = emprestimoLivroRepository.encontrarEmprestimoLivroPeloId((new EmprestimoLivroId(UUID.fromString(input.getEmprestimoLivroId()))))
                    .orElseThrow(()-> new RuntimeException("Empréstimo não encontrado"));

            if (!emprestimoLivro.estaAtrasado()){
                throw new RuntimeException("Empréstimo não está atrasado");
            }


            long diasAtrasado = emprestimoLivro.obterDiasAtrasado();
            BigDecimal valorMulta = MULTA_DIARIA.multiply(BigDecimal.valueOf(diasAtrasado));

            Multa multa = new Multa(
                    MultaId.generate(),
                    emprestimoLivro,
                    valorMulta
            );

            multaRepository.salvarMulta(multa);

            return new CalcularMultaOutputDto(
                    multa.getId().value().toString(),
                    valorMulta,
                    multa.getStatus().toString()
            );

        }catch (RuntimeException e){
            throw e;
        }
    }
}
