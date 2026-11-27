package br.ufpb.dcx.clara.lucena.sistemaGenrenciaAtividades;

import java.util.List;


import java.util.List;

public interface GerenciadorAtividades {

    public void cadastrar(Atividade atividade) throws AtividadeDuplicadaException;

    public Atividade buscar(String titulo, String disciplina, String tipo) throws AtividadeNaoEncontradaException;

    public void remover(String titulo, String disciplina, String tipo) throws AtividadeNaoEncontradaException;

    public void concluir(String titulo, String disciplina, String tipo) throws AtividadeNaoEncontradaException;

    public List<Atividade> listarTodas();

    public List<Atividade> listarPendentes();

}


