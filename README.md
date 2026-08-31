# Estrutura do Projeto

```text
ssrc/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── evandrossj/
│   │           └── library/
│   │               │
│   │               ├── application/
│   │               │   ├── calcularMultaUsecase/
│   │               │   ├── devolverLivroUseCase/
│   │               │   ├── emprestarLivroUseCase/
│   │               │   │   ├── EmprestarLivroInputDto.java
│   │               │   │   ├── EmprestarLivroOutputDto.java
│   │               │   │   └── EmprestarLivroUseCase.java
│   │               │   └── renovarEmprestimoLivroUseCase/
│   │               │
│   │               ├── domain/
│   │               │   ├── emprestimoLivro/
│   │               │   │   ├── EmprestimoLivro.java
│   │               │   │   ├── EmprestimoLivroId.java
│   │               │   │   ├── EmprestimoLivroStatus.java
│   │               │   │   └── IEmprestimoLivroRepository.java
│   │               │   ├── livro/
│   │               │   ├── multa/
│   │               │   └── usuario/
│   │               │
│   │               ├── infrastructure/
│   │               │   └── persistence/
│   │               │       ├── EmprestimoLivroRepositorySQL.java
│   │               │       ├── LivroRepositorySQL.java
│   │               │       ├── MultaRepositorySQL.java
│   │               │       └── UsuarioRepositorySQL.java
│   │               │
│   │               ├── presentation/
│   │               │   └── LivroController.java
│   │               │
│   │               └── LibraryApplication.java
│   │
│   └── resources/
│
└── test/
