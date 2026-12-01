<%@page import="java.util.List"%>
<%@page import="model.Lead"%>
<%@page import="model.Servico"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>SDR Tasks - Editar Lead</title>

        <style>
            body {
                font-family: Arial;
                margin: 30px;
            }

            form {
                width: 400px;
            }

            label {
                display: block;
                margin-top: 10px;
            }

            input, select {
                width: 100%;
                padding: 8px;
                box-sizing: border-box;
            }

            button {
                margin-top: 15px;
                padding: 10px 20px;
            }
        </style>
    </head>

    <body>

        <h1>Editar Lead</h1>

        <%
            Lead lead = (Lead) request.getAttribute("lead");

            List<Servico> servicos
                    = (List<Servico>) request.getAttribute("servicos");
        %>

        <form action="ManterLead" method="post">

            <input type="hidden"
                   name="id"
                   value="<%= lead.id() %>">

            <label>Nome:</label>
            <input type="text"
                   name="nome"
                   value="<%= lead.nome() %>"
                   required>

            <label>Empresa:</label>
            <input type="text"
                   name="empresa"
                   value="<%= lead.empresa() %>">

            <label>E-mail:</label>
            <input type="email"
                   name="email"
                   value="<%= lead.email() %>">

            <label>Telefone:</label>
            <input type="text"
                   name="telefone"
                   value="<%= lead.telefone() %>">

            <label>LinkedIn:</label>
            <input type="text"
                   name="linkedin"
                   value="<%= lead.linkedin() %>">

            <label>Temperatura:</label>
            <select name="temperatura">

                <option value="FRIO"
                        <%= "FRIO".equals(lead.temperatura())
                                ? "selected" : "" %>>
                    FRIO
                </option>

                <option value="MORNO"
                        <%= "MORNO".equals(lead.temperatura())
                                ? "selected" : "" %>>
                    MORNO
                </option>

                <option value="QUENTE"
                        <%= "QUENTE".equals(lead.temperatura())
                                ? "selected" : "" %>>
                    QUENTE
                </option>

            </select>

            <label>Status:</label>
            <select name="status">

                <option value="NOVO"
                        <%= "NOVO".equals(lead.status())
                                ? "selected" : "" %>>
                    NOVO
                </option>

                <option value="EM_CONTATO"
                        <%= "EM_CONTATO".equals(lead.status())
                                ? "selected" : "" %>>
                    EM_CONTATO
                </option>

                <option value="QUALIFICADO"
                        <%= "QUALIFICADO".equals(lead.status())
                                ? "selected" : "" %>>
                    QUALIFICADO
                </option>

            </select>

            <label>Serviço:</label>
            <select name="servicoId">

                <%
                    for (Servico servico : servicos) {
                %>

                <option value="<%= servico.id() %>"
                        <%= servico.id() == lead.servicoId()
                                ? "selected" : "" %>>

                    <%= servico.nome() %>

                </option>

                <%
                    }
                %>

            </select>

            <button type="submit"
                    name="acao"
                    value="AtualizarLead">
                Atualizar
            </button>

        </form>

        <p>
            <a href="ManterLead?acao=ConsultarTodosLead">
                Voltar para Leads
            </a>
        </p>

    </body>
</html>