package controller;

import dao.TarefaDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultarTarefasConcluidasAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        TarefaDAO tarefaDAO = new TarefaDAO();

        request.setAttribute(
                "tarefas",
                tarefaDAO.consultarConcluidas()
        );

        return "listarTarefas.jsp";
    }
}