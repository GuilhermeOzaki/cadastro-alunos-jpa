# Cadastro de Alunos com JPA

Sistema simples de cadastro de alunos usando JPA e Hibernate.

## Estrutura do Projeto

```
cadastro-alunos/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── br/edu/ifsp/saocarlos/
        │       ├── modelo/
        │       │   └── Aluno.java
        │       ├── dao/
        │       │   └── AlunoDao.java
        │       ├── util/
        │       │   └── JPAUtil.java
        │       └── testes/
        │           └── CadastroAlunos.java
        └── resources/
            └── META-INF/
                └── persistence.xml
```

## Como Compilar e Executar

### 1. Compilar
```bash
mvn compile
```

### 2. Executar
```bash
mvn exec:java -Dexec.mainClass="br.edu.ifsp.saocarlos.testes.CadastroAlunos"
```

## Funcionalidades

O programa oferece um menu com as seguintes opções:

1. **Cadastrar aluno** - Adiciona um novo aluno ao banco de dados
2. **Excluir aluno** - Remove um aluno existente (por ID)
3. **Alterar aluno** - Modifica dados de um aluno cadastrado
4. **Buscar aluno pelo nome** - Localiza alunos pelo nome (busca parcial)
5. **Listar alunos** - Exibe todos os alunos com cálculo de média e status
6. **Sair** - Encerra o programa

## Dados do Aluno

O sistema armazena os seguintes dados de cada aluno:
- **ID** - Identificador único (gerado automaticamente)
- **Nome** - Nome completo do aluno
- **RA** - Registro Acadêmico (único no sistema)
- **Email** - Endereço de email
- **Nota 1** - Primeira nota (0 a 10)
- **Nota 2** - Segunda nota (0 a 10)
- **Nota 3** - Terceira nota (0 a 10)

## Cálculos Automáticos

- **Média** = (Nota1 + Nota2 + Nota3) / 3
- **Status** = APROVADO (se média >= 7) ou REPROVADO (se média < 7)

## Banco de Dados

O sistema utiliza H2 (banco de dados em memória/arquivo).
Um arquivo `alunos.mv.db` será criado automaticamente na pasta `./data/` para armazenar os dados.

## Exemplo de Uso

```
=================================
** CADASTRO DE ALUNOS **
=================================
1 - Cadastrar aluno
2 - Excluir aluno
3 - Alterar aluno
4 - Buscar aluno pelo nome
5 - Listar alunos (com status aprovação)
6 - FIM

Digite a opção desejada: 1

=== CADASTRO DE ALUNO ===
Digite o nome: Asdrubal
Digite o RA: RA111
Digite o email: asd@gmail.com
Digite a nota 1: 7
Digite a nota 2: 8
Digite a nota 3: 8

✓ Aluno cadastrado com sucesso!
```

## Notas Importantes

- O RA deve ser único no sistema
- Todos os campos são obrigatórios
- Os dados são persistidos no banco de dados
- O programa mantém um loop até que você escolha sair (opção 6)
