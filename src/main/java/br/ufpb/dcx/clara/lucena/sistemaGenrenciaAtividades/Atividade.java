package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;
import java.io.Serializable;
import java.util.Objects;

public class Atividade implements Serializable {

    private static final long serialVersionUID = 1L;

    private String titulo;
    private String professor;
    private String disciplina;
    private String tipo;
    private String descricao;
    private String prazo;
    private boolean concluida;

    public Atividade(String titulo, String professor, String disciplina, String tipo, String descricao, String prazo) {

        this.titulo = titulo;
        this.professor = professor;
        this.disciplina = disciplina;
        this.tipo = tipo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.concluida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getProfessor() {
        return professor;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPrazo() {
        return prazo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo +
                "\nProfessor: " + professor +
                "\nDisciplina: " + disciplina +
                "\nTipo: " + tipo +
                "\nDescricao: " + descricao +
                "\nPrazo: " + prazo +
                "\nStatus: " +
                (concluida ? "Concluida" : "Pendente");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Atividade atividade = (Atividade) o;
        return Objects.equals(titulo, atividade.titulo) && Objects.equals(disciplina, atividade.disciplina) && Objects.equals(tipo, atividade.tipo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, disciplina, tipo);
    }
}
