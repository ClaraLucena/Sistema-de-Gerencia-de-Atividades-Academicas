package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;

import java.util.ArrayList;
import java.util.List;

public class OrganizadorAtividades implements GerenciadorAtividades{
    private ArrayList<Atividade> atividades;

    public OrganizadorAtividades(){
        this.atividades = new ArrayList<>();
    }
    @Override
    public void cadastrar(Atividade atividade) throws AtividadeDuplicadaException{

        for(Atividade a : atividades){
            if(a.getTitulo().equals(atividade.getTitulo())
            && a.getDisciplina().equals(atividade.getDisciplina())
            && a.getTipo().equals(atividade.getTipo())){
                throw new AtividadeDuplicadaException("Essa atividade já está cadastrada!");
            }
        }
        atividades.add(atividade);
    }
    @Override
    public Atividade buscar(String titulo, String disciplina, String tipo) throws AtividadeNaoEncontradaException{
        for(Atividade a : atividades){
            if(a.getTitulo().equals(titulo)
            && a.getDisciplina().equals(disciplina)
            && a.getTipo().equals(tipo)){
                return a;
            }
        }
        throw new AtividadeNaoEncontradaException("Atividade não encontrada!");
    }
    @Override
    public void remover(String titulo, String disciplina, String tipo) throws AtividadeNaoEncontradaException {

        Atividade atividade = buscar(titulo, disciplina, tipo);

        atividades.remove(atividade);
    }

    @Override
    public void concluir(String titulo, String disciplina, String tipo) throws AtividadeNaoEncontradaException {
        Atividade atividade = buscar(titulo, disciplina, tipo);
        atividade.setConcluida(true);
    }

    @Override
    public List<Atividade> listarTodas() {
        return List.of();
    }

    @Override
    public List<Atividade> listarPendentes() {
        return List.of();
    }

}

