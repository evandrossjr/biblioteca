package com.evandrossj.library.presentation;


import com.evandrossj.library.application.listarEmprestimoUseCase.ListarEmprestimosOutputDTO;
import com.evandrossj.library.application.listarEmprestimoUseCase.ListarEmprestimosUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {

    private final ListarEmprestimosUseCase listarEmprestimosUseCase;

    public EmprestimoController(ListarEmprestimosUseCase listarEmprestimosUseCase) {
        this.listarEmprestimosUseCase = listarEmprestimosUseCase;
    }

    @GetMapping
    public ResponseEntity<List<ListarEmprestimosOutputDTO>> listar(
            @RequestParam(name = "usuarioId", required = false)String  usuarioId){
        return ResponseEntity.ok(listarEmprestimosUseCase.executar(usuarioId));
    }

}
