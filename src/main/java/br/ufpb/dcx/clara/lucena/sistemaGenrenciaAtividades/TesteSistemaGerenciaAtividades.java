package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;
import java.util.Scanner;


public class TesteSistemaGerenciaAtividades {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        GerenciadorAtividades sistema =
                new OrganizadorAtividades();

        int opcao;
        do {
            System.out.println("\n===== ORGANIZA AÍ =====");
            System.out.println("1 - Cadastrar atividade");
            System.out.println("2 - Buscar atividade");
            System.out.println("3 - Listar atividades");
            System.out.println("4 - Concluir atividade");
            System.out.println("5 - Remover atividade");
            System.out.println("6 - Listar pendentes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = leitor.nextInt();

            switch (opcao) {
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção ainda não implementada!");
            }

        } while (opcao != 0);

        leitor.close();
    }

}
