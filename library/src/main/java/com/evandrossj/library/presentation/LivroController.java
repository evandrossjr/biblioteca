package com.evandrossj.library.presentation;

import com.evandrossj.library.application.calcularMultaUsecase.CalcularMultaInputDto;
import com.evandrossj.library.application.calcularMultaUsecase.CalcularMultaOutputDto;
import com.evandrossj.library.application.calcularMultaUsecase.CalcularMultaUseCase;
import com.evandrossj.library.application.devolverLivroUseCase.DevolverLivroUseCase;
import com.evandrossj.library.application.devolverLivroUseCase.DevolverLivroInputDto;
import com.evandrossj.library.application.devolverLivroUseCase.DevolverLivroOutputDto;
import com.evandrossj.library.application.empresetarLivroUseCase.EmprestarLivroInputDto;
import com.evandrossj.library.application.empresetarLivroUseCase.EmprestarLivroOutputDto;
import com.evandrossj.library.application.empresetarLivroUseCase.EmprestarLivroUseCase;
import com.evandrossj.library.application.renovarEmprestimoLivroUseCase.RenovarEmprestimoLivroInputDto;
import com.evandrossj.library.application.renovarEmprestimoLivroUseCase.RenovarEmprestimoLivroOutputDto;
import com.evandrossj.library.application.renovarEmprestimoLivroUseCase.RenovarEmprestimoLivroUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final EmprestarLivroUseCase emprestarLivroUseCase;
    private final DevolverLivroUseCase devolverLivroUseCase;
    private final RenovarEmprestimoLivroUseCase renovarEmprestimoLivroUseCase;
    private final CalcularMultaUseCase calcularMultaUseCase;

    public LivroController(EmprestarLivroUseCase emprestarLivroUseCase,
                           DevolverLivroUseCase devolverLivroUseCase,
                           RenovarEmprestimoLivroUseCase renovarEmprestimoLivroUseCase,
                           CalcularMultaUseCase calcularMultaUseCase) {
        this.emprestarLivroUseCase = emprestarLivroUseCase;
        this.devolverLivroUseCase = devolverLivroUseCase;
        this.renovarEmprestimoLivroUseCase = renovarEmprestimoLivroUseCase;
        this.calcularMultaUseCase = calcularMultaUseCase;
    }


    @PostMapping("/emprestar")
    public ResponseEntity<EmprestarLivroOutputDto> emprestar(@RequestBody EmprestarLivroInputDto input){
        try {
            EmprestarLivroOutputDto result = emprestarLivroUseCase.executar(input);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }


    @PostMapping("/devolver")
    public ResponseEntity<DevolverLivroOutputDto> devolver(@RequestBody DevolverLivroInputDto input){
        try {
            DevolverLivroOutputDto result = devolverLivroUseCase.executar(input);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }



    @PostMapping("/renovar")
    public ResponseEntity<RenovarEmprestimoLivroOutputDto> renovarLivro(@RequestBody RenovarEmprestimoLivroInputDto input){
        try {
            RenovarEmprestimoLivroOutputDto result = renovarEmprestimoLivroUseCase.executar(input);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }



    @PostMapping("/calcular-multa")
    public ResponseEntity<CalcularMultaOutputDto> calcularMulta(@RequestBody CalcularMultaInputDto input){
        try {
            CalcularMultaOutputDto result = calcularMultaUseCase.executar(input);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }
}
