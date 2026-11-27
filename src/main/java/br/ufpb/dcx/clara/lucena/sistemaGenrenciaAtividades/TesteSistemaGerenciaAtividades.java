
package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;

import javax.swing.JOptionPane;
import java.io.IOException;
import java.util.List;

public class TesteSistemaGerenciaAtividades {

    public static void main(String[] args) {

        GerenciadorAtividades sistema;

        try {
            sistema = new OrganizadorAtividades();

        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Erro ao recuperar atividades: " + e.getMessage());
            return;
        }

        GravadorDeAtividades gravador = new GravadorDeAtividades();

        while (true) {

            String opcao = JOptionPane.showInputDialog(
                            "1 - Cadastrar atividade\n" +
                            "2 - Buscar atividade\n" +
                            "3 - Listar atividades\n" +
                            "4 - Concluir atividade\n" +
                            "5 - Remover atividade\n" +
                            "6 - Listar pendentes\n" +
                            "0 - Salvar e sair\n\n" +
                            "Escolha uma opção:");

            if (opcao == null) {
                opcao = "0";
            }

            switch (opcao.trim()) {

                case "1": {
                    String titulo = pedirCampo("Título:");
                    if (titulo == null) break;

                    String professor = pedirCampo("Professor:");
                    if (professor == null) break;

                    String disciplina = pedirCampo("Disciplina:");
                    if (disciplina == null) break;

                    String tipo = (String) JOptionPane.showInputDialog(null, "Escolha o tipo de atividade:", "Tipo de atividade", JOptionPane.QUESTION_MESSAGE, null, new String[]{"Prova", "Trabalho", "Tarefa"}, "Prova");

                    if (tipo == null) break;

                    String descricao = pedirCampo("Descrição:");
                    if (descricao == null) break;

                    String prazo = pedirCampo("Prazo (dd/mm/aaaa):");
                    if (prazo == null) break;

                    Atividade atividade = new Atividade(titulo, professor, disciplina, tipo, descricao, prazo);

                    try {
                        sistema.cadastrar(atividade);

                        JOptionPane.showMessageDialog(null, "Atividade cadastrada com sucesso!");

                    } catch (AtividadeDuplicadaException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }

                case "2": {
                    String[] dados = pedirIdentificacao();
                    if (dados == null) break;

                    try {
                        Atividade encontrada = sistema.buscar(dados[0], dados[1], dados[2]);

                        JOptionPane.showMessageDialog(null, encontrada.toString(), "Atividade encontrada", JOptionPane.INFORMATION_MESSAGE);

                    } catch (AtividadeNaoEncontradaException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }

                case "3": {
                    mostrarAtividades(sistema.listarTodas(), "Todas as atividades");
                    break;
                }

                case "4": {
                    String[] dados = pedirIdentificacao();
                    if (dados == null) break;

                    try {
                        sistema.concluir(dados[0], dados[1], dados[2]);

                        JOptionPane.showMessageDialog(null, "Atividade concluída com sucesso!");

                    } catch (AtividadeNaoEncontradaException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }

                case "5": {
                    String[] dados = pedirIdentificacao();
                    if (dados == null) break;

                    try {
                        sistema.remover(dados[0], dados[1], dados[2]);

                        JOptionPane.showMessageDialog(null, "Atividade removida com sucesso!");

                    } catch (AtividadeNaoEncontradaException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }

                case "6": {
                    mostrarAtividades(sistema.listarPendentes(), "Atividades pendentes");
                    break;
                }

                case "0": {
                    try {
                        gravador.gravarAtividades(sistema.listarTodas());

                        JOptionPane.showMessageDialog(null, "Atividades salvas com sucesso!\n");

                        return;

                    } catch (IOException e) {
                        JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opção inválida!");
            }
        }
    }
    // Solicita um campo ao usuário

    private static String pedirCampo(String mensagem) {

        String resposta = JOptionPane.showInputDialog(mensagem);

        if (resposta == null) {
            return null;
        }

        if (resposta.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "O campo não pode ficar vazio!");
            return null;
        }

        return resposta.trim();
    }

    // Solicita os dados para identificar uma atividade

    private static String[] pedirIdentificacao() {

        String titulo = pedirCampo("Título da atividade:");
        if (titulo == null) return null;

        String disciplina = pedirCampo("Disciplina:");
        if (disciplina == null) return null;

        String tipo = (String) JOptionPane.showInputDialog(null, "Tipo de atividade:", "Selecionar tipo", JOptionPane.QUESTION_MESSAGE, null, new String[]{"Prova", "Trabalho", "Tarefa"}, "Prova");

        if (tipo == null) return null;

        return new String[]{titulo, disciplina, tipo};
    }

    // Mostra as atividades cadastradas

    private static void mostrarAtividades(
            List<Atividade> lista, String titulo) {

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma atividade encontrada.");
            return;
        }

        StringBuilder mensagem = new StringBuilder();

        for (Atividade atividade : lista) {
            mensagem.append(atividade.toString());
            mensagem.append("\n ----------------- \n");

        }

        JOptionPane.showMessageDialog(null, mensagem.toString(), titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}
