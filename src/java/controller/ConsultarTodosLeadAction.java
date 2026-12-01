package controller;

import dao.LeadDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultarTodosLeadAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        LeadDAO leadDAO = new LeadDAO();

        request.setAttribute("leads", leadDAO.consultarTodos());

        return "listarLeads.jsp";
    }
}