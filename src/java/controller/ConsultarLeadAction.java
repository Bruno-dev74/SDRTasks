package controller;

import dao.LeadDAO;
import dao.ServicoDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Lead;

public class ConsultarLeadAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        LeadDAO leadDAO = new LeadDAO();
        Lead lead = leadDAO.consultarPorId(id);

        ServicoDAO servicoDAO = new ServicoDAO();

        request.setAttribute("lead", lead);
        request.setAttribute(
                "servicos",
                servicoDAO.consultarTodos()
        );

        return "editarLead.jsp";
    }
}