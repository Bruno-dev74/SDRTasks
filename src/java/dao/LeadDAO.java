package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Lead;
import util.FabricaConexao;
import java.sql.Statement;

public class LeadDAO {

    //além de inserir, retorna o ID do Lead para automação das tarefas.
    public int inserir(Lead lead) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "INSERT INTO sdrtasks_lead "
                + "(nome, empresa, email, telefone, linkedin, temperatura, "
                + "status, servico_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement comando = conexao.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS
        );

        comando.setString(1, lead.nome());
        comando.setString(2, lead.empresa());
        comando.setString(3, lead.email());
        comando.setString(4, lead.telefone());
        comando.setString(5, lead.linkedin());
        comando.setString(6, lead.temperatura());
        comando.setString(7, lead.status());
        comando.setInt(8, lead.servicoId());

        comando.executeUpdate();

        ResultSet resultado = comando.getGeneratedKeys();

        int id = 0;

        if (resultado.next()) {
            id = resultado.getInt(1);
        }

        resultado.close();
        comando.close();
        conexao.close();

        return id;
    }

    public Lead consultarPorId(int id) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "SELECT * FROM sdrtasks_lead WHERE id = ?";

        PreparedStatement comando = conexao.prepareStatement(sql);
        comando.setInt(1, id);

        ResultSet resultado = comando.executeQuery();

        Lead lead = null;

        if (resultado.next()) {
            lead = montarLead(resultado);
        }

        resultado.close();
        comando.close();
        conexao.close();

        return lead;
    }

    public List<Lead> consultarTodos() throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "SELECT * FROM sdrtasks_lead ORDER BY id";

        PreparedStatement comando = conexao.prepareStatement(sql);
        ResultSet resultado = comando.executeQuery();

        List<Lead> leads = new ArrayList<>();

        while (resultado.next()) {
            leads.add(montarLead(resultado));
        }

        resultado.close();
        comando.close();
        conexao.close();

        return leads;
    }

    public void atualizar(Lead lead) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "UPDATE sdrtasks_lead SET "
                + "nome = ?, empresa = ?, email = ?, telefone = ?, "
                + "linkedin = ?, temperatura = ?, status = ?, servico_id = ? "
                + "WHERE id = ?";

        PreparedStatement comando = conexao.prepareStatement(sql);

        comando.setString(1, lead.nome());
        comando.setString(2, lead.empresa());
        comando.setString(3, lead.email());
        comando.setString(4, lead.telefone());
        comando.setString(5, lead.linkedin());
        comando.setString(6, lead.temperatura());
        comando.setString(7, lead.status());
        comando.setInt(8, lead.servicoId());
        comando.setInt(9, lead.id());

        comando.executeUpdate();

        comando.close();
        conexao.close();
    }

    public void deletar(Lead lead) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "DELETE FROM sdrtasks_lead WHERE id = ?";

        PreparedStatement comando = conexao.prepareStatement(sql);
        comando.setInt(1, lead.id());

        comando.executeUpdate();

        comando.close();
        conexao.close();
    }

    private Lead montarLead(ResultSet resultado) throws Exception {
        return Lead.getBuilder()
                .comId(resultado.getInt("id"))
                .comNome(resultado.getString("nome"))
                .comEmpresa(resultado.getString("empresa"))
                .comEmail(resultado.getString("email"))
                .comTelefone(resultado.getString("telefone"))
                .comLinkedin(resultado.getString("linkedin"))
                .comTemperatura(resultado.getString("temperatura"))
                .comStatus(resultado.getString("status"))
                .comServicoId(resultado.getInt("servico_id"))
                .comDataCriacao(resultado.getTimestamp("data_criacao"))
                .constroi();
    }
}

