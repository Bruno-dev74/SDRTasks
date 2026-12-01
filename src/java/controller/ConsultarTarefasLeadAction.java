package controller;

import dao.TarefaDAO;
import dao.LeadDAO;
import model.Lead;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultarTarefasLeadAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        int leadId = Integer.parseInt(
                request.getParameter("leadId")
        );

        LeadDAO leadDAO = new LeadDAO();
        Lead lead = leadDAO.consultarPorId(leadId);
        if (lead == null) {
            throw new IllegalArgumentException("Lead nao encontrado");
        }

        TarefaDAO tarefaDAO = new TarefaDAO();

        request.setAttribute(
                "tarefas",
                tarefaDAO.consultarPorLead(lead)
        );

        return "listarTarefas.jsp";
    }
}

