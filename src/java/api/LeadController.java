package api;

import com.google.gson.Gson;
import model.Lead;
import service.LeadService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import model.Tarefa;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/api/leads/*")
public class LeadController extends HttpServlet {

    private final LeadService leadService = new LeadService();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            String caminho = request.getPathInfo();

            consultar(caminho, response);

        } catch (NumberFormatException erro) {
            responderErro(response, 400, "ID invalido");

        } catch (Exception erro) {
            responderErro(response, 500, "Erro ao consultar dados");
        }
    }

    private void consultar(String caminho,
            HttpServletResponse response) throws Exception {

        if (caminho == null || caminho.equals("/")) {

            List<Lead> leads = leadService.consultarTodos();
            responder(response, leads);
            return;
        }

        String[] partes = caminho.substring(1).split("/");

        int id = Integer.parseInt(partes[0]);

        Lead lead = leadService.consultarPorId(id);

        if (lead == null) {
            responderErro(response, 404, "Lead nao encontrado");
            return;
        }

        consultarRecurso(partes, lead, response);
    }

    private void consultarRecurso(String[] partes, Lead lead,
            HttpServletResponse response) throws Exception {

        if (partes.length == 1) {
            responder(response, lead);
            return;
        }

        if (partes.length == 2 && "tarefas".equals(partes[1])) {

            List<Tarefa> tarefas = leadService.consultarTarefas(lead);
            responder(response, tarefas);
            return;
        }

        responderErro(response, 404, "Caminho nao encontrado");
    }

    private void responder(HttpServletResponse response,
            Object dados) throws IOException {

        String json = gson.toJson(dados);

        response.setStatus(200);

        PrintWriter saida = response.getWriter();
        saida.print(json);
    }

    private void responderErro(HttpServletResponse response,
            int status, String mensagem) throws IOException {

        response.setStatus(status);

        String mensagemJson = gson.toJson(mensagem);
        String json = "{\"erro\":" + mensagemJson + "}";

        PrintWriter saida = response.getWriter();
        saida.print(json);
    }
}