
<%@page import="java.util.List"%>
<%@page import="model.Tarefa"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>SDR Tasks - Tarefas</title>

        <style>
            body {
                font-family: Arial;
                margin: 30px;
            }

            a {
                margin-right: 10px;
            }

            table {
                border-collapse: collapse;
                width: 100%;
                margin-top: 20px;
            }

            th, td {
                border: 1px solid #ccc;
                padding: 8px;
                text-align: left;
            }

            th {
                background-color: #eeeeee;
            }

            #modalConclusao {
                display: none;
                position: fixed;
                inset: 0;
                background: rgba(0, 0, 0, 0.5);
                justify-content: center;
                align-items: center;
                z-index: 999;
            }

            .conteudoModal {
                background: white;
                padding: 25px;
                border-radius: 10px;
                width: 320px;
                max-width: 85%;
            }

            .botaoSim {
                background: #198754;
                color: white;
                padding: 10px 18px;
                border: 0;
                border-radius: 5px;
                cursor: pointer;
            }

            .botaoNao {
                background: #dc3545;
                color: white;
                padding: 10px 18px;
                border: 0;
                border-radius: 5px;
                cursor: pointer;
            }
        </style>
    </head>

    <body>

        <h1>Tarefas</h1>

        <p>
            <a href="ManterTarefa?acao=ConsultarTodasTarefas">
                Todas
            </a>

            <a href="ManterTarefa?acao=ConsultarTarefasPendentes">
                Pendentes
            </a>

            <a href="ManterTarefa?acao=ConsultarTarefasConcluidas">
                Concluídas
            </a>
        </p>

        <%
            List<Tarefa> tarefas
                    = (List<Tarefa>) request.getAttribute("tarefas");
        %>

        <table>
            <tr>
                <th>ID</th>
                <th>Lead</th>
                <th>Tipo</th>
                <th>Título</th>
                <th>Descrição</th>
                <th>Data prevista</th>
                <th>Data conclusão</th>
                <th>Status</th>
                <th>Tentativa</th>
                <th>Data criação</th>
                <th>Ação</th>
            </tr>

            <%
                if (tarefas != null) {
                    for (Tarefa tarefa : tarefas) {
            %>

            <tr>
                <td><%= tarefa.id() %></td>
                <td><%= tarefa.leadId() %></td>
                <td><%= tarefa.tipo() %></td>
                <td><%= tarefa.titulo() %></td>
                <td><%= tarefa.descricao() %></td>
                <td><%= tarefa.dataPrevista() %></td>
                <td><%= tarefa.dataConclusao() %></td>
                <td><%= tarefa.status() %></td>
                <td><%= tarefa.tentativa() %></td>
                <td><%= tarefa.dataCriacao() %></td>

                <td>
                    <% if ("PENDENTE".equals(tarefa.status())) { %>

                        <form action="ManterTarefa" method="post"
                              id="form-<%= tarefa.id() %>">

                            <input type="hidden" name="id"
                                   value="<%= tarefa.id() %>">

                            <input type="hidden" name="resultado"
                                   id="resultado-<%= tarefa.id() %>">

                            <button type="button"
                                    onclick="abrirConclusao(<%= tarefa.id() %>)">
                                Concluir
                            </button>
                        </form>

                    <% } %>
                </td>
            </tr>

            <%
                    }
                }
            %>

        </table>

        <p>
            <a href="ManterLead?acao=ConsultarTodosLead">
                Voltar para Leads
            </a>
        </p>

        <div id="modalConclusao">
            <div class="conteudoModal">

                <h3>Concluir tarefa</h3>

                <p>Você conseguiu sucesso com este lead?</p>

                <button class="botaoSim"
                        onclick="selecionarResultado('SIM')">
                    Sim, consegui!
                </button>

                <button class="botaoNao"
                        onclick="selecionarResultado('NAO')">
                    Não consegui
                </button>

                <p>
                    <button type="button" onclick="fecharConclusao()">
                        Cancelar
                    </button>
                </p>

            </div>
        </div>

        <script>
            let tarefaSelecionada = null;

            function abrirConclusao(id) {
                tarefaSelecionada = id;

                document.getElementById("modalConclusao")
                    .style.display = "flex";
            }

            function fecharConclusao() {
                document.getElementById("modalConclusao")
                    .style.display = "none";

                tarefaSelecionada = null;
            }

            function selecionarResultado(resultado) {
                if (tarefaSelecionada === null) {
                    return;
                }

                document.getElementById(
                    "resultado-" + tarefaSelecionada
                ).value = resultado;

                document.getElementById(
                    "form-" + tarefaSelecionada
                ).submit();
            }
        </script>

    </body>
</html>
