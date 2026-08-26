package com.evandrossj.library.application.renovarEmprestimoLivroUseCase;


import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivroId;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RenovarEmprestimoLivroUseCase {

    private final IEmprestimoLivroRepository emprestimoLivroRepository;


    public RenovarEmprestimoLivroUseCase(IEmprestimoLivroRepository emprestimoLivroRepository) {
        this.emprestimoLivroRepository = emprestimoLivroRepository;
    }


    public RenovarEmprestimoLivroOutputDto executar(RenovarEmprestimoLivroInputDto input){

        try{
            EmprestimoLivro emprestimoLivro = emprestimoLivroRepository.encontrarEmprestimoLivroPeloId(new EmprestimoLivroId(UUID.fromString(input.getEmprestimoId())))
                    .orElseThrow(()-> new RuntimeException("Empréstimo não encontrado"));

            if (emprestimoLivro.getQuantidadeRenovacoes() >= 3) {
                throw new RuntimeException("Número máximo de renovações alcançado!");
            }

            if(emprestimoLivro.estaAtrasado()){
                throw new RuntimeException("Não é possível renovar empréstimo atrasado");
            }

            emprestimoLivro.renovar();
            emprestimoLivroRepository.atualizarEmprestimoLivro(emprestimoLivro);

            return new RenovarEmprestimoLivroOutputDto(
                    emprestimoLivro.getId().value().toString(),
                    emprestimoLivro.getDataVencimento(),
                    emprestimoLivro.getQuantidadeRenovacoes()
            );
        } catch (RuntimeException e) {
            throw e;
        }
    }



}
