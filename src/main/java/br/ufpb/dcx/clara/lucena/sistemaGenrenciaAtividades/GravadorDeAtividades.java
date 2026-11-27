package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;

import java.io.IOException;
import java.util.List;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;


public class GravadorDeAtividades {
    public void gravarAtividades(List<Atividade> atividades) throws IOException{
        try (ObjectOutputStream gravador = new ObjectOutputStream(new FileOutputStream("atividades.dat"))){
            gravador.writeObject(atividades);
        }
    }
    @SuppressWarnings("unchecked")
    public List<Atividade> recuperarAtividades() throws IOException, ClassNotFoundException{
        try (ObjectInputStream leitor =
                     new ObjectInputStream(
                             new FileInputStream("atividades.dat"))) {

            return (List<Atividade>) leitor.readObject();
        }
    }
}
