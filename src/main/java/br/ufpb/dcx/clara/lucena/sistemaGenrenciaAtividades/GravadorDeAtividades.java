
package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GravadorDeAtividades {

    public void gravarAtividades(List<Atividade> atividades) throws IOException {

        try (BufferedWriter gravador = new BufferedWriter(new FileWriter("atividades.txt"))) {

            for (Atividade a : atividades) {

                gravador.write(a.getTitulo() + "###" + a.getProfessor() + "###" + a.getDisciplina() + "###" + a.getTipo() + "###" + a.getDescricao() + "###" + a.getPrazo() + "###" + a.isConcluida());

                gravador.newLine();
            }
        }
    }

    public List<Atividade> recuperarAtividades() throws IOException {

        List<Atividade> atividades = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader("atividades.txt"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split("###", -1);

                if (dados.length != 7) {throw new IOException("Arquivo de atividades inválido!");
                }

                Atividade atividade = new Atividade(dados[0], dados[1], dados[2], dados[3], dados[4], dados[5]);

                if (!dados[6].equals("true") && !dados[6].equals("false")) {throw new IOException("Status inválido no arquivo!");
                }

                atividade.setConcluida(Boolean.parseBoolean(dados[6]));

                atividades.add(atividade);
            }
        }

        return atividades;
    }
}
