package service;

import dao.LeadDAO;
import dao.TarefaDAO;
import model.Lead;
import model.Tarefa;
import java.util.List;

public class LeadService {

    private final LeadDAO leadDAO = new LeadDAO();
    private final TarefaDAO tarefaDAO = new TarefaDAO();

    public List<Lead> consultarTodos() throws Exception {
        return leadDAO.consultarTodos();
    }

    public Lead consultarPorId(int id) throws Exception {
        return leadDAO.consultarPorId(id);
    }

    public List<Tarefa> consultarTarefas(Lead lead) throws Exception {
        return tarefaDAO.consultarPorLead(lead);
    }
}