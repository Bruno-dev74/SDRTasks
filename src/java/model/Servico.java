package model;

import java.sql.Timestamp;

public class Servico {

    private int id;
    private String nome;
    private String categoria;
    private String descricao;
    private String modalidade;
    private double valorMensal;
    private double valorImplantacao;
    private int prazoImplantacaoDias;
    private boolean ativo;
    private Timestamp dataCriacao;

    private Servico() {
    }

    public static ServicoBuilder getBuilder() {
        return new ServicoBuilder();
    }

    public int id() {
        return id;
    }

    public String nome() {
        return nome;
    }

    public String categoria() {
        return categoria;
    }

    public String descricao() {
        return descricao;
    }

    public String modalidade() {
        return modalidade;
    }

    public double valorMensal() {
        return valorMensal;
    }

    public double valorImplantacao() {
        return valorImplantacao;
    }

    public int prazoImplantacaoDias() {
        return prazoImplantacaoDias;
    }

    public boolean ativo() {
        return ativo;
    }

    public Timestamp dataCriacao() {
        return dataCriacao;
    }

    public static class ServicoBuilder {

        private final Servico servico;

        public ServicoBuilder() {
            servico = new Servico();
        }

        public ServicoBuilder comId(int id) {
            servico.id = id;
            return this;
        }

        public ServicoBuilder comNome(String nome) {
            servico.nome = nome;
            return this;
        }

        public ServicoBuilder comCategoria(String categoria) {
            servico.categoria = categoria;
            return this;
        }

        public ServicoBuilder comDescricao(String descricao) {
            servico.descricao = descricao;
            return this;
        }

        public ServicoBuilder comModalidade(String modalidade) {
            servico.modalidade = modalidade;
            return this;
        }

        public ServicoBuilder comValorMensal(double valorMensal) {
            servico.valorMensal = valorMensal;
            return this;
        }

        public ServicoBuilder comValorImplantacao(double valorImplantacao) {
            servico.valorImplantacao = valorImplantacao;
            return this;
        }

        public ServicoBuilder comPrazoImplantacaoDias(int prazoImplantacaoDias) {
            servico.prazoImplantacaoDias = prazoImplantacaoDias;
            return this;
        }

        public ServicoBuilder comAtivo(boolean ativo) {
            servico.ativo = ativo;
            return this;
        }

        public ServicoBuilder comDataCriacao(Timestamp dataCriacao) {
            servico.dataCriacao = dataCriacao;
            return this;
        }

        public Servico constroi() {
            return servico;
        }
    }
}