package controller;

import dao.TarefaDAO;
import dao.ITarefaDAO;
import decorator.ConclusaoTarefa;
import decorator.ConclusaoTarefaSimples;
import decorator.SucessoDecorator;
import decorator.InsucessoDecorator;
import java.sql.Connection;
import model.Tarefa;
import util.FabricaConexao;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ManterTarefa", urlPatterns = {"/ManterTarefa"})
public class ManterTarefa extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        if (acao == null) {
            acao = "ConsultarTodasTarefas";
        }

        try {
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

        try {
            String identificador = request.getParameter("id");
            int id = Integer.parseInt(identificador);
            String resultado = request.getParameter("resultado");

            concluirTarefa(id, resultado);

            response.sendRedirect(
                    request.getContextPath()
                    + "/ManterLead?acao=ConsultarTodosLead");

        } catch (Exception erro) {
            throw new ServletException(erro);
        }
    }

    private void concluirTarefa(int id, String resultado)
            throws Exception {

        validarResultado(resultado);

        try (Connection conexao = FabricaConexao.getConexaoMySQL()) {

            conexao.setAutoCommit(false);

            executarConclusao(conexao, id, resultado);
        }
    }

    private void executarConclusao(Connection conexao,
            int id, String resultado) throws Exception {

        try {
            ITarefaDAO tarefaDAO = new TarefaDAO(conexao);

            Tarefa tarefa = tarefaDAO.consultarPorId(id);

            validarTarefa(tarefa);

            ConclusaoTarefa conclusao =
                    selecionarDecorator(resultado, tarefaDAO);

            conclusao.concluir(tarefa);

            conexao.commit();

        } catch (Exception erro) {
            conexao.rollback();
            throw erro;
        }
    }

    private void validarResultado(String resultado) {

        if (!"SIM".equals(resultado) && !"NAO".equals(resultado)) {
            throw new IllegalArgumentException("Resultado invalido");
        }
    }

    private void validarTarefa(Tarefa tarefa) {

        if (tarefa == null || !"PENDENTE".equals(tarefa.status())) {
            throw new IllegalArgumentException(
                    "Tarefa nao encontrada ou nao pendente");
        }
    }

    private ConclusaoTarefa selecionarDecorator(
            String resultado, ITarefaDAO tarefaDAO) {

        ConclusaoTarefa conclusao =
                new ConclusaoTarefaSimples(tarefaDAO);

        if ("SIM".equals(resultado)) {
            return new SucessoDecorator(conclusao, tarefaDAO);
        }

        return new InsucessoDecorator(conclusao, tarefaDAO);
    }
}