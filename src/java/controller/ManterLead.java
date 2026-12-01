package controller;

import dao.ServicoDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ManterLead", urlPatterns = {"/ManterLead"})
public class ManterLead extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        if (acao == null) {
            acao = "ConsultarTodosLead";
        }

        try {

            if ("Novo".equals(acao)) {
                ServicoDAO servicoDAO = new ServicoDAO();

                request.setAttribute(
                        "servicos",
                        servicoDAO.consultarTodos()
                );

                request.getRequestDispatcher("cadastroLead.jsp")
                        .forward(request, response);

                return;
            }

            String nomeClasse = "controller." + acao + "Action";

            ICommand command = (ICommand) Class.forName(nomeClasse)
                    .getDeclaredConstructor()
                    .newInstance();

            String pagina = command.executar(request, response);

            request.getRequestDispatcher(pagina)
                    .forward(request, response);

        } catch (Exception erro) {
            throw new ServletException(erro);
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String acao = request.getParameter("acao");

        try {
            String nomeClasse = "controller." + acao + "Action";

            ICommand command = (ICommand) Class.forName(nomeClasse)
                    .getDeclaredConstructor()
                    .newInstance();

            String pagina = command.executar(request, response);

            response.sendRedirect(
                    request.getContextPath() + "/" + pagina
            );

        } catch (Exception erro) {
            throw new ServletException(erro);
        }
    }
}