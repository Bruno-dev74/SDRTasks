package controller;

import approach.Approach;
import approach.ApproachFactory;
import dao.LeadDAO;
import dao.TarefaDAO;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Lead;
import model.Tarefa;

public class CadastrarLeadAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        Lead lead = Lead.getBuilder()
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

        int leadId = leadDAO.inserir(lead);

        ApproachFactory factory = new ApproachFactory();
        Approach approach = factory.criarApproach(
                lead.temperatura()
        );

        List<Tarefa> tarefas = approach.criarTarefas(leadId);

        TarefaDAO tarefaDAO = new TarefaDAO();

        for (Tarefa tarefa : tarefas) {
            tarefaDAO.inserir(tarefa);
        }

        return "ManterLead?acao=ConsultarTodosLead";
    }
}