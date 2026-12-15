package com.evandrossj.library.infraestructure.config;


import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivro;
import com.evandrossj.library.domain.emprestimoLivro.EmprestimoLivroId;
import com.evandrossj.library.domain.emprestimoLivro.IEmprestimoLivroRepository;
import com.evandrossj.library.domain.livro.ILivroRepository;
import com.evandrossj.library.domain.livro.Livro;
import com.evandrossj.library.domain.livro.LivroId;
import com.evandrossj.library.domain.usuario.IUsuarioRepository;
import com.evandrossj.library.domain.usuario.Usuario;
import com.evandrossj.library.domain.usuario.UsuarioId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.UUID;

@Component
public class DadosIniciais implements CommandLineRunner {

    public static final String USUARIO_ATIVO_ID = "11111111-1111-1111-1111-111111111111";
    public static final String USUARIO_INATIVO_ID = "22222222-2222-2222-2222-222222222222";
    public static final String LIVRO_ARQUITETURA_LIMPA_ID = "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa";
    public static final String LIVRO_USE_A_CABECA_JAVA_ID = "bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb";
    public static final String LIVRO_ENTENDENDO_ALGORITMOS_ID = "cccccccc-cccc-cccc-cccc-cccccccccccc";
    public static final String EMPRESTIMO_ATRASADO_ID = "eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee";

    private final ILivroRepository livroRepository;
    private final IUsuarioRepository usuarioRepository;
    private final IEmprestimoLivroRepository emprestimoLivroRepository;
    private final boolean habilitado;

    public DadosIniciais(ILivroRepository livroRepository, IUsuarioRepository usuarioRepository, IEmprestimoLivroRepository emprestimoLivroRepository, @Value("${library.seed.enabled:true}") boolean habilitado) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.emprestimoLivroRepository = emprestimoLivroRepository;
        this.habilitado = habilitado;
    }


    @Override
    public void run(String... args) throws Exception {

        Usuario kali = new Usuario(new UsuarioId(UUID.fromString(USUARIO_ATIVO_ID)), "Kali Silva", true);
        Usuario isis = new Usuario(new UsuarioId(UUID.fromString(USUARIO_INATIVO_ID)), "Isis Souza", false);
        usuarioRepository.salvarUsuario(kali);
        usuarioRepository.salvarUsuario(isis);

        livroRepository.salvarLivro(
                new Livro(
                        new LivroId(UUID.fromString(LIVRO_ARQUITETURA_LIMPA_ID)),
                        "Arquitetura Limpa",
                        "Robert C. Martin",
                        3,
                        3)
        );

        livroRepository.salvarLivro(
                new Livro(
                        new LivroId(UUID.fromString(LIVRO_USE_A_CABECA_JAVA_ID)),
                        "Use a Cabeça Java",
                        "Kathy Sierra, Bert Bates, Trisha Gee",
                        1,
                        2)
        );

        Livro padrao = new Livro(
                new LivroId(UUID.fromString(LIVRO_ENTENDENDO_ALGORITMOS_ID)),
                "Entendendo Algoritmos",
                "Aditya Y. Bhargava",
                2,
                2
        );

        EmprestimoLivro atrasado = new EmprestimoLivro(
                new EmprestimoLivroId(UUID.fromString(EMPRESTIMO_ATRASADO_ID)),
                padrao,
                kali,
                LocalDate.now().minusDays(30));
        padrao.restoreStock();
        livroRepository.salvarLivro(padrao);
        emprestimoLivroRepository.salvarEmprestimoLivro(atrasado);


    }
}
