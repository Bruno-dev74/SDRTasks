package model;

import java.sql.Timestamp;

public class Tarefa {

    private int id;
    private int leadId;
    private String tipo;
    private String titulo;
    private String descricao;
    private Timestamp dataPrevista;
    private Timestamp dataConclusao;
    private String status;
    private int tentativa;
    private Timestamp dataCriacao;

    private Tarefa() {
    }

    public static TarefaBuilder getBuilder() {
        return new TarefaBuilder();
    }

    public int id() {
        return id;
    }

    public int leadId() {
        return leadId;
    }

    public String tipo() {
        return tipo;
    }

    public String titulo() {
        return titulo;
    }

    public String descricao() {
        return descricao;
    }

    public Timestamp dataPrevista() {
        return dataPrevista;
    }

    public Timestamp dataConclusao() {
        return dataConclusao;
    }

    public String status() {
        return status;
    }

    public int tentativa() {
        return tentativa;
    }

    public Timestamp dataCriacao() {
        return dataCriacao;
    }

    public static class TarefaBuilder {

        private final Tarefa tarefa;

        public TarefaBuilder() {
            tarefa = new Tarefa();
        }

        public TarefaBuilder comId(int id) {
            tarefa.id = id;
            return this;
        }

        public TarefaBuilder comLeadId(int leadId) {
            tarefa.leadId = leadId;
            return this;
        }

        public TarefaBuilder comTipo(String tipo) {
            tarefa.tipo = tipo;
            return this;
        }

        public TarefaBuilder comTitulo(String titulo) {
            tarefa.titulo = titulo;
            return this;
        }

        public TarefaBuilder comDescricao(String descricao) {
            tarefa.descricao = descricao;
            return this;
        }

        public TarefaBuilder comDataPrevista(Timestamp dataPrevista) {
            tarefa.dataPrevista = dataPrevista;
            return this;
        }

        public TarefaBuilder comDataConclusao(Timestamp dataConclusao) {
            tarefa.dataConclusao = dataConclusao;
            return this;
        }

        public TarefaBuilder comStatus(String status) {
            tarefa.status = status;
            return this;
        }

        public TarefaBuilder comTentativa(int tentativa) {
            tarefa.tentativa = tentativa;
            return this;
        }

        public TarefaBuilder comDataCriacao(Timestamp dataCriacao) {
            tarefa.dataCriacao = dataCriacao;
            return this;
        }

        public Tarefa constroi() {
            return tarefa;
        }
    }
}