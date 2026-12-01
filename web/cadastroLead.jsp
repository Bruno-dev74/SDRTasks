<%@page import="java.util.List"%>
<%@page import="model.Servico"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>SDR Tasks - Cadastrar Lead</title>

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

        <h1>Cadastrar Lead</h1>

        <%
            List<Servico> servicos
                    = (List<Servico>) request.getAttribute("servicos");
        %>

        <form action="ManterLead" method="post">

            <input type="hidden"
                   name="acao"
                   value="CadastrarLead">

            <label>Nome:</label>
            <input type="text"
                   name="nome"
                   required>

            <label>Empresa:</label>
            <input type="text"
                   name="empresa">

            <label>E-mail:</label>
            <input type="email"
                   name="email">

            <label>Telefone:</label>
            <input type="text"
                   name="telefone">

            <label>LinkedIn:</label>
            <input type="text"
                   name="linkedin">

            <label>Temperatura:</label>
            <select name="temperatura" required>
                <option value="FRIO">Frio</option>
                <option value="MORNO">Morno</option>
                <option value="QUENTE">Quente</option>
            </select>

            <label>Status:</label>
            <select name="status" required>
                <option value="NOVO">Novo</option>
                <option value="EM_CONTATO">Em contato</option>
                <option value="QUALIFICADO">Qualificado</option>
            </select>

            <label>Serviço:</label>
            <select name="servicoId" required>

                <%
                    if (servicos != null) {
                        for (Servico servico : servicos) {
                %>

                <option value="<%= servico.id() %>">
                    <%= servico.nome() %>
                </option>

                <%
                        }
                    }
                %>

            </select>

            <button type="submit">
                Cadastrar
            </button>

        </form>

        <p>
            <a href="ManterLead?acao=ConsultarTodosLead">
                Voltar para Leads
            </a>
        </p>

    </body>
</html>