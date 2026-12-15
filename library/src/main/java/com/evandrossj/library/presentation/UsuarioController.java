package com.evandrossj.library.presentation;


import com.evandrossj.library.application.cadastrarUsuarioUseCase.CadastrarUsuarioInputDTO;
import com.evandrossj.library.application.cadastrarUsuarioUseCase.CadastrarUsuarioOutputDTO;
import com.evandrossj.library.application.cadastrarUsuarioUseCase.CadastrarUsuarioUseCase;
import com.evandrossj.library.application.listarLivrosUseCase.ListarLivroOutputDTO;
import com.evandrossj.library.application.listarLivrosUseCase.ListarLivrosUseCase;
import com.evandrossj.library.application.listarUsuariosUseCase.ListarUsuarioUseCase;
import com.evandrossj.library.application.listarUsuariosUseCase.ListarUsuariosOutputDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {


    private final CadastrarUsuarioUseCase cadastrarUsuarioUseCase;
    private final ListarUsuarioUseCase listarUsuariosUseCase;


    public UsuarioController(CadastrarUsuarioUseCase cadastrarUsuarioUseCase, ListarUsuarioUseCase listarUsuariosUseCase ) {
        this.cadastrarUsuarioUseCase = cadastrarUsuarioUseCase;
        this.listarUsuariosUseCase = listarUsuariosUseCase;
    }

    @PostMapping
    public ResponseEntity<CadastrarUsuarioOutputDTO> cadastrar(@RequestBody CadastrarUsuarioInputDTO input){
        CadastrarUsuarioOutputDTO result = cadastrarUsuarioUseCase.executar(input);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping
    public ResponseEntity<List<ListarUsuariosOutputDTO>> listar(){
        return ResponseEntity.ok(listarUsuariosUseCase.executar());
    }
}
