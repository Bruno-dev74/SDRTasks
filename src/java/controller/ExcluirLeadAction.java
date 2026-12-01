package controller;

import dao.LeadDAO;
import dao.TarefaDAO;
import model.Lead;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ExcluirLeadAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        LeadDAO leadDAO = new LeadDAO();
        Lead lead = leadDAO.consultarPorId(id);
        if (lead == null) {
            throw new IllegalArgumentException("Lead nao encontrado");
        }

        TarefaDAO tarefaDAO = new TarefaDAO();
        tarefaDAO.deletarPorLead(lead);
        leadDAO.deletar(lead);

        return "ManterLead?acao=ConsultarTodosLead";
    }
}
