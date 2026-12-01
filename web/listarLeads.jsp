<%@page import="java.util.List"%>
<%@page import="model.Lead"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>SDR Tasks - Leads</title>

        <style>
            body {
                font-family: Arial;
                margin: 30px;
            }

            table {
                border-collapse: collapse;
                width: 100%;
            }

            th, td {
                border: 1px solid #ccc;
                padding: 8px;
                text-align: left;
            }

            th {
                background-color: #eeeeee;
            }

            td a {
                margin-right: 10px;
            }
        </style>
    </head>

    <body>

        <h1>Leads</h1>

        <p>
            <a href="ManterLead?acao=Novo">
                Cadastrar novo Lead
            </a>
        </p>

        <%
            List<Lead> leads
                    = (List<Lead>) request.getAttribute("leads");
        %>

        <table>
            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Empresa</th>
                <th>E-mail</th>
                <th>Telefone</th>
                <th>Temperatura</th>
                <th>Status</th>
                <th>Serviço</th>
                <th>LinkedIn</th>
                <th>Data criação</th>
                <th>Ações</th>
            </tr>

            <%
                if (leads != null) {
                    for (Lead lead : leads) {
            %>

            <tr>
                <td><%= lead.id() %></td>
                <td><%= lead.nome() %></td>
                <td><%= lead.empresa() %></td>
                <td><%= lead.email() %></td>
                <td><%= lead.telefone() %></td>
                <td><%= lead.temperatura() %></td>
                <td><%= lead.status() %></td>
                <td><%= lead.servicoId() %></td>
                <td><%= lead.linkedin() %></td>
                <td><%= lead.dataCriacao() %></td>

                <td>
                    <a href="ManterLead?acao=ConsultarLead&id=<%= lead.id() %>">
                        Editar
                    </a>

                    <a href="ManterLead?acao=ExcluirLead&id=<%= lead.id() %>">
                        Excluir
                    </a>

                    <a href="ManterTarefa?acao=ConsultarTarefasLead&leadId=<%= lead.id() %>">
                        Ver tarefas
                    </a>
                </td>
            </tr>

            <%
                    }
                }
            %>

        </table>

    </body>
</html>