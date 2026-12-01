package controller;

import dao.TarefaDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultarTarefasPendentesAction implements ICommand {

    @Override
    public String executar(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        TarefaDAO tarefaDAO = new TarefaDAO();

        request.setAttribute(
                "tarefas",
                tarefaDAO.consultarPendentes()
        );

        return "listarTarefas.jsp";
    }
}