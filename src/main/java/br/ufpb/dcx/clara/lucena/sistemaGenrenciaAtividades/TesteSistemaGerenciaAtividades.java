
package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;

import java.util.Scanner;
import java.util.List;

public class TesteSistemaGerenciaAtividades {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        GerenciadorAtividades sistema =
                new OrganizadorAtividades();

        int opcao;

        do {
            System.out.println("1 - Cadastrar atividade");
            System.out.println("2 - Buscar atividade");
            System.out.println("3 - Listar atividades");
            System.out.println("4 - Concluir atividade");
            System.out.println("5 - Remover atividade");
            System.out.println("6 - Listar pendentes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(leitor.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
                opcao = -1;
                continue;
            }

            switch (opcao) {

                case 1:
                    System.out.println("\nCADASTRAR ATIVIDADE");

                    System.out.print("Título: ");
                    String titulo = leitor.nextLine();

                    System.out.print("Professor: ");
                    String professor = leitor.nextLine();

                    System.out.print("Disciplina: ");
                    String disciplina = leitor.nextLine();

                    System.out.print("Tipo (Prova, Trabalho ou Tarefa): ");
                    String tipo = leitor.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = leitor.nextLine();

                    System.out.print("Prazo: ");
                    String prazo = leitor.nextLine();

                    Atividade atividade = new Atividade(
                            titulo, professor, disciplina,
                            tipo, descricao, prazo
                    );

                    try {
                        sistema.cadastrar(atividade);
                        System.out.println(
                                "Atividade cadastrada com sucesso!"
                        );
                    } catch (AtividadeDuplicadaException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("\nBUSCAR ATIVIDADE");

                    System.out.print("Título: ");
                    String tituloBusca = leitor.nextLine();

                    System.out.print("Disciplina: ");
                    String disciplinaBusca = leitor.nextLine();

                    System.out.print("Tipo: ");
                    String tipoBusca = leitor.nextLine();

                    try {
                        Atividade encontrada = sistema.buscar(
                                tituloBusca, disciplinaBusca, tipoBusca
                        );

                        System.out.println("\n" + encontrada);

                    } catch (AtividadeNaoEncontradaException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("\nTODAS AS ATIVIDADES");

                    List<Atividade> todas = sistema.listarTodas();

                    if (todas.isEmpty()) {
                        System.out.println("Nenhuma atividade cadastrada.");
                    } else {
                        for (Atividade a : todas) {
                            System.out.println("\n" + a);
                        }
                    }
                    break;

                case 4:
                    System.out.println("\nCONCLUIR ATIVIDADE");

                    System.out.print("Título: ");
                    String tituloConcluir = leitor.nextLine();

                    System.out.print("Disciplina: ");
                    String disciplinaConcluir = leitor.nextLine();

                    System.out.print("Tipo: ");
                    String tipoConcluir = leitor.nextLine();

                    try {
                        sistema.concluir(
                                tituloConcluir,
                                disciplinaConcluir,
                                tipoConcluir
                        );

                        System.out.println(
                                "Atividade concluída com sucesso!"
                        );

                    } catch (AtividadeNaoEncontradaException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("\nREMOVER ATIVIDADE");

                    System.out.print("Título: ");
                    String tituloRemover = leitor.nextLine();

                    System.out.print("Disciplina: ");
                    String disciplinaRemover = leitor.nextLine();

                    System.out.print("Tipo: ");
                    String tipoRemover = leitor.nextLine();

                    try {
                        sistema.remover(
                                tituloRemover,
                                disciplinaRemover,
                                tipoRemover
                        );

                        System.out.println(
                                "Atividade removida com sucesso!"
                        );

                    } catch (AtividadeNaoEncontradaException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.println("\nATIVIDADES PENDENTES");

                    List<Atividade> pendentes =
                            sistema.listarPendentes();

                    if (pendentes.isEmpty()) {
                        System.out.println(
                                "Nenhuma atividade pendente."
                        );
                    } else {
                        for (Atividade a : pendentes) {
                            System.out.println("\n" + a);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 0);

        leitor.close();
    }
}