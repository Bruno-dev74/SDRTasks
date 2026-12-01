package controller;

import dao.LeadDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Lead;

public class AtualizarLeadAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        Lead lead = Lead.getBuilder()
                .comId(Integer.parseInt(request.getParameter("id")))
                .comNome(request.getParameter("nome"))
                .comEmpresa(request.getParameter("empresa"))
                .comEmail(request.getParameter("email"))
                .comTelefone(request.getParameter("telefone"))
                .comLinkedin(request.getParameter("linkedin"))
                .comTemperatura(request.getParameter("temperatura"))
                .comStatus(request.getParameter("status"))
                .comServicoId(Integer.parseInt(
                        request.getParameter("servicoId")))
                .constroi();

        LeadDAO leadDAO = new LeadDAO();
        leadDAO.atualizar(lead);

        return "ManterLead?acao=ConsultarTodosLead";
    }
}