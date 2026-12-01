package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Servico;
import util.FabricaConexao;

public class ServicoDAO {

    public Servico consultarPorId(int id) throws Exception {

        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "SELECT * FROM sdrtasks_servico WHERE id = ?";

        PreparedStatement comando = conexao.prepareStatement(sql);
        comando.setInt(1, id);

        ResultSet resultado = comando.executeQuery();

        Servico servico = null;

        if (resultado.next()) {
            servico = montarServico(resultado);
        }

        resultado.close();
        comando.close();
        conexao.close();

        return servico;
    }

    public List<Servico> consultarTodos() throws Exception {

        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "SELECT * FROM sdrtasks_servico ORDER BY id";

        PreparedStatement comando = conexao.prepareStatement(sql);

        ResultSet resultado = comando.executeQuery();

        List<Servico> servicos = new ArrayList<>();

        while (resultado.next()) {
            servicos.add(montarServico(resultado));
        }

        resultado.close();
        comando.close();
        conexao.close();

        return servicos;
    }

    private Servico montarServico(ResultSet resultado) throws Exception {

        return Servico.getBuilder()
                .comId(resultado.getInt("id"))
                .comNome(resultado.getString("nome"))
                .comCategoria(resultado.getString("categoria"))
                .comDescricao(resultado.getString("descricao"))
                .comModalidade(resultado.getString("modalidade"))
                .comValorMensal(resultado.getDouble("valor_mensal"))
                .comValorImplantacao(resultado.getDouble("valor_implantacao"))
                .comPrazoImplantacaoDias(
                        resultado.getInt("prazo_implantacao_dias"))
                .comAtivo(resultado.getBoolean("ativo"))
                .comDataCriacao(
                        resultado.getTimestamp("data_criacao"))
                .constroi();
    }
}