package model;

import java.sql.Timestamp;

public class Lead {

    private int id;
    private String nome;
    private String empresa;
    private String email;
    private String telefone;
    private String linkedin;
    private String temperatura;
    private String status;
    private int servicoId;
    private Timestamp dataCriacao;

    private Lead() {
    }

    public static LeadBuilder getBuilder() {
        return new LeadBuilder();
    }

    public int id() {
        return id;
    }

    public String nome() {
        return nome;
    }

    public String empresa() {
        return empresa;
    }

    public String email() {
        return email;
    }

    public String telefone() {
        return telefone;
    }

    public String linkedin() {
        return linkedin;
    }

    public String temperatura() {
        return temperatura;
    }

    public String status() {
        return status;
    }

    public int servicoId() {
        return servicoId;
    }

    public Timestamp dataCriacao() {
        return dataCriacao;
    }

    public static class LeadBuilder {

        private final Lead lead;

        public LeadBuilder() {
            lead = new Lead();
        }

        public LeadBuilder comId(int id) {
            lead.id = id;
            return this;
        }

        public LeadBuilder comNome(String nome) {
            lead.nome = nome;
            return this;
        }

        public LeadBuilder comEmpresa(String empresa) {
            lead.empresa = empresa;
            return this;
        }

        public LeadBuilder comEmail(String email) {
            lead.email = email;
            return this;
        }

        public LeadBuilder comTelefone(String telefone) {
            lead.telefone = telefone;
            return this;
        }

        public LeadBuilder comLinkedin(String linkedin) {
            lead.linkedin = linkedin;
            return this;
        }

        public LeadBuilder comTemperatura(String temperatura) {
            lead.temperatura = temperatura;
            return this;
        }

        public LeadBuilder comStatus(String status) {
            lead.status = status;
            return this;
        }

        public LeadBuilder comServicoId(int servicoId) {
            lead.servicoId = servicoId;
            return this;
        }

        public LeadBuilder comDataCriacao(Timestamp dataCriacao) {
            lead.dataCriacao = dataCriacao;
            return this;
        }

        public Lead constroi() {
            return lead;
        }
    }
}