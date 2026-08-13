package br.edu.ifsp.saocarlos.testes;

import br.edu.ifsp.saocarlos.dao.RepositorioAluno;
import br.edu.ifsp.saocarlos.modelo.Aluno;
import br.edu.ifsp.saocarlos.util.GerenciadorBD;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Aplicacao {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 6) {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarAluno(scanner);
                    break;
                case 2:
                    removerAluno(scanner);
                    break;
                case 3:
                    atualizarAluno(scanner);
                    break;
                case 4:
                    procurarAlunoPorNome(scanner);
                    break;
                case 5:
                    exibirTodosAlunos();
                    break;
                case 6:
                    System.out.println("\nPrograma finalizado!");
                    break;
                default:
                    System.out.println("\nOpção inválida!");
            }

            if (opcao != 6) {
                System.out.println("\nPressione ENTER para continuar...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=================================");
        System.out.println("** CADASTRO DE ALUNOS **");
        System.out.println("=================================");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Remover aluno");
        System.out.println("3 - Atualizar aluno");
        System.out.println("4 - Procurar aluno por nome");
        System.out.println("5 - Exibir todos os alunos");
        System.out.println("6 - Sair");
        System.out.print("\nDigite a opção desejada: ");
    }

    private static void cadastrarAluno(Scanner scanner) {
        System.out.println("\n=== CADASTRO DE ALUNO ===");

        EntityManager em = GerenciadorBD.obterConexao();
        RepositorioAluno repositorio = new RepositorioAluno(em);

        try {
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine().trim();

            System.out.print("Digite o RA: ");
            String ra = scanner.nextLine().trim();

            if (repositorio.buscarPorRa(ra) != null) {
                System.out.println("Erro: RA já cadastrado!");
                return;
            }

            System.out.print("Digite o email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Digite a nota 1: ");
            BigDecimal nota1 = new BigDecimal(scanner.nextLine().trim());

            System.out.print("Digite a nota 2: ");
            BigDecimal nota2 = new BigDecimal(scanner.nextLine().trim());

            System.out.print("Digite a nota 3: ");
            BigDecimal nota3 = new BigDecimal(scanner.nextLine().trim());

            Aluno aluno = new Aluno(nome, ra, email, nota1, nota2, nota3);

            em.getTransaction().begin();
            repositorio.salvar(aluno);
            em.getTransaction().commit();

            System.out.println("✓ Aluno cadastrado com sucesso!");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    private static void removerAluno(Scanner scanner) {
        System.out.println("\n=== REMOVER ALUNO ===");

        EntityManager em = GerenciadorBD.obterConexao();
        RepositorioAluno repositorio = new RepositorioAluno(em);

        try {
            System.out.print("Digite o ID do aluno: ");
            Long id = Long.parseLong(scanner.nextLine().trim());

            Aluno aluno = repositorio.obterPorId(id);
            if (aluno == null) {
                System.out.println("Aluno não encontrado!");
                return;
            }

            System.out.println("\nAluno a remover:");
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("RA: " + aluno.getRa());
            System.out.print("\nTem certeza? (S/N): ");
            String confirmacao = scanner.nextLine().trim().toUpperCase();

            if ("S".equals(confirmacao)) {
                em.getTransaction().begin();
                repositorio.remover(id);
                em.getTransaction().commit();
                System.out.println("✓ Aluno removido!");
            }

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Erro: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    private static void atualizarAluno(Scanner scanner) {
        System.out.println("\n=== ATUALIZAR ALUNO ===");

        EntityManager em = GerenciadorBD.obterConexao();
        RepositorioAluno repositorio = new RepositorioAluno(em);

        try {
            System.out.print("Digite o ID do aluno: ");
            Long id = Long.parseLong(scanner.nextLine().trim());

            Aluno aluno = repositorio.obterPorId(id);
            if (aluno == null) {
                System.out.println("Aluno não encontrado!");
                return;
            }

            System.out.println("\nDados atuais:");
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("Email: " + aluno.getEmail());
            System.out.println("Nota 1: " + aluno.getNota1());
            System.out.println("Nota 2: " + aluno.getNota2());
            System.out.println("Nota 3: " + aluno.getNota3());

            System.out.println("\n--- Digite os novos dados (deixe em branco para manter) ---");

            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            if (!nome.isEmpty()) {
                aluno.setNome(nome);
            }

            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty()) {
                aluno.setEmail(email);
            }

            System.out.print("Nota 1: ");
            String nota1Str = scanner.nextLine().trim();
            if (!nota1Str.isEmpty()) {
                aluno.setNota1(new BigDecimal(nota1Str));
            }

            System.out.print("Nota 2: ");
            String nota2Str = scanner.nextLine().trim();
            if (!nota2Str.isEmpty()) {
                aluno.setNota2(new BigDecimal(nota2Str));
            }

            System.out.print("Nota 3: ");
            String nota3Str = scanner.nextLine().trim();
            if (!nota3Str.isEmpty()) {
                aluno.setNota3(new BigDecimal(nota3Str));
            }

            em.getTransaction().begin();
            repositorio.atualizar(aluno);
            em.getTransaction().commit();

            System.out.println("✓ Aluno atualizado!");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Erro: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    private static void procurarAlunoPorNome(Scanner scanner) {
        System.out.println("\n=== PROCURAR ALUNO PELO NOME ===");

        EntityManager em = GerenciadorBD.obterConexao();
        RepositorioAluno repositorio = new RepositorioAluno(em);

        try {
            System.out.print("Digite o nome (ou parte dele): ");
            String nome = scanner.nextLine().trim();

            List<Aluno> alunos = repositorio.buscarPorNome(nome);

            if (alunos.isEmpty()) {
                System.out.println("Nenhum aluno encontrado!");
            } else {
                System.out.println("\n--- Resultado ---");
                for (Aluno aluno : alunos) {
                    System.out.println("\nID: " + aluno.getId());
                    System.out.println("Nome: " + aluno.getNome());
                    System.out.println("RA: " + aluno.getRa());
                    System.out.println("Email: " + aluno.getEmail());
                    System.out.println("Nota 1: " + aluno.getNota1());
                    System.out.println("Nota 2: " + aluno.getNota2());
                    System.out.println("Nota 3: " + aluno.getNota3());
                    System.out.println("Média: " + aluno.calcularMedia());
                    System.out.println("Status: " + aluno.getStatus());
                }
            }

        } finally {
            em.close();
        }
    }

    private static void exibirTodosAlunos() {
        System.out.println("\n=== LISTAGEM DE ALUNOS ===");

        EntityManager em = GerenciadorBD.obterConexao();
        RepositorioAluno repositorio = new RepositorioAluno(em);

        try {
            List<Aluno> alunos = repositorio.obterTodos();

            if (alunos.isEmpty()) {
                System.out.println("Nenhum aluno cadastrado!");
            } else {
                System.out.println("\nTOTAL DE ALUNOS: " + alunos.size());
                System.out.println(String.format(
                    "%-5s | %-15s | %-10s | %-20s | %-6s | %-6s | %-6s | %-8s | %-10s",
                    "ID", "Nome", "RA", "Email", "N1", "N2", "N3", "Média", "Status"
                ));
                System.out.println("-".repeat(100));

                for (Aluno aluno : alunos) {
                    System.out.println(String.format(
                        "%-5d | %-15s | %-10s | %-20s | %-6.2f | %-6.2f | %-6.2f | %-8.2f | %-10s",
                        aluno.getId(),
                        aluno.getNome(),
                        aluno.getRa(),
                        aluno.getEmail(),
                        aluno.getNota1(),
                        aluno.getNota2(),
                        aluno.getNota3(),
                        aluno.calcularMedia(),
                        aluno.getStatus()
                    ));
                }
            }

        } finally {
            em.close();
        }
    }
}
