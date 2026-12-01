package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Tarefa;
import model.Lead;
import util.FabricaConexao;

public class TarefaDAO implements ITarefaDAO {

    private final Connection conexaoTransacao;

    public TarefaDAO() {
        this(null);
    }

    public TarefaDAO(Connection conexaoTransacao) {
        this.conexaoTransacao = conexaoTransacao;
    }

    public void inserir(Tarefa tarefa) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "INSERT INTO sdrtasks_tarefa "
                + "(lead_id, tipo, titulo, descricao, data_prevista, "
                + "data_conclusao, status, tentativa) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement comando = conexao.prepareStatement(sql);

        comando.setInt(1, tarefa.leadId());
        comando.setString(2, tarefa.tipo());
        comando.setString(3, tarefa.titulo());
        comando.setString(4, tarefa.descricao());
        comando.setTimestamp(5, tarefa.dataPrevista());
        comando.setTimestamp(6, tarefa.dataConclusao());
        comando.setString(7, tarefa.status());
        comando.setInt(8, tarefa.tentativa());

        comando.executeUpdate();

        comando.close();
        conexao.close();
    }

    @Override
    public Tarefa consultarPorId(int id) throws Exception {
        if (conexaoTransacao != null) {
            return consultarPorId(conexaoTransacao, id, true);
        }
        try (Connection conexao = FabricaConexao.getConexaoMySQL()) {
            return consultarPorId(conexao, id, false);
        }
    }

    private Tarefa consultarPorId(Connection conexao, int id,
            boolean bloquear) throws Exception {
        String sql = "SELECT * FROM sdrtasks_tarefa WHERE id = ?"
                + (bloquear ? " FOR UPDATE" : "");
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, id);
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next() ? montarTarefa(resultado) : null;
            }
        }
    }

    public List<Tarefa> consultarTodos() throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "SELECT * FROM sdrtasks_tarefa ORDER BY id";

        PreparedStatement comando = conexao.prepareStatement(sql);
        ResultSet resultado = comando.executeQuery();

        List<Tarefa> tarefas = montarLista(resultado);

        resultado.close();
        comando.close();
        conexao.close();

        return tarefas;
    }

    public void atualizar(Tarefa tarefa) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "UPDATE sdrtasks_tarefa SET "
                + "lead_id = ?, tipo = ?, titulo = ?, descricao = ?, "
                + "data_prevista = ?, data_conclusao = ?, status = ?, "
                + "tentativa = ? WHERE id = ?";

        PreparedStatement comando = conexao.prepareStatement(sql);

        comando.setInt(1, tarefa.leadId());
        comando.setString(2, tarefa.tipo());
        comando.setString(3, tarefa.titulo());
        comando.setString(4, tarefa.descricao());
        comando.setTimestamp(5, tarefa.dataPrevista());
        comando.setTimestamp(6, tarefa.dataConclusao());
        comando.setString(7, tarefa.status());
        comando.setInt(8, tarefa.tentativa());
        comando.setInt(9, tarefa.id());

        comando.executeUpdate();

        comando.close();
        conexao.close();
    }

    public void deletar(Tarefa tarefa) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "DELETE FROM sdrtasks_tarefa WHERE id = ?";

        PreparedStatement comando = conexao.prepareStatement(sql);
        comando.setInt(1, tarefa.id());

        comando.executeUpdate();

        comando.close();
        conexao.close();
    }

    public List<Tarefa> consultarPendentes() throws Exception {
        String sql = "SELECT * FROM sdrtasks_tarefa "
                + "WHERE status = 'PENDENTE' "
                + "ORDER BY data_prevista";

        return consultarPorFiltro(sql);
    }

    public List<Tarefa> consultarAtrasadas() throws Exception {
        String sql = "SELECT * FROM sdrtasks_tarefa "
                + "WHERE status = 'PENDENTE' "
                + "AND data_prevista < NOW() "
                + "ORDER BY data_prevista";

        return consultarPorFiltro(sql);
    }

    public List<Tarefa> consultarConcluidas() throws Exception {
        String sql = "SELECT * FROM sdrtasks_tarefa "
                + "WHERE status = 'CONCLUIDA' "
                + "ORDER BY data_conclusao DESC";

        return consultarPorFiltro(sql);
    }
    
    @Override
    public void concluir(Tarefa tarefa) throws Exception {
        String sql = "UPDATE sdrtasks_tarefa "
                + "SET status = 'CONCLUIDA', data_conclusao = NOW() "
                + "WHERE id = ? AND status = 'PENDENTE'";
        int alteradas = executarAtualizacao(sql, tarefa.id());
        if (alteradas != 1) {
            throw new IllegalStateException("A tarefa nao esta pendente.");
        }
    }

    @Override
    public void dispensarRestantes(Tarefa tarefa) throws Exception {
        String sql = "UPDATE sdrtasks_tarefa SET status = 'NAO_NECESSARIO' "
                + "WHERE lead_id = ? AND id <> ? "
                + "AND status IN ('PENDENTE', 'AGUARDANDO')";
        executarAtualizacao(sql, tarefa.leadId(), tarefa.id());
    }

    @Override
    public void avancarTentativa(Tarefa tarefa) throws Exception {
        String sql = "UPDATE sdrtasks_tarefa "
                + "SET status = 'PENDENTE', tentativa = ? "
                + "WHERE lead_id = ? AND status = 'AGUARDANDO' "
                + "ORDER BY data_prevista, id LIMIT 1";
        executarAtualizacao(sql, tarefa.tentativa() + 1, tarefa.leadId());
    }

    private int executarAtualizacao(String sql, int... parametros)
            throws Exception {
        if (conexaoTransacao != null) {
            return executarAtualizacao(conexaoTransacao, sql, parametros);
        }
        try (Connection conexao = FabricaConexao.getConexaoMySQL()) {
            return executarAtualizacao(conexao, sql, parametros);
        }
    }

    private int executarAtualizacao(Connection conexao, String sql,
            int... parametros) throws Exception {
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            for (int i = 0; i < parametros.length; i++) {
                comando.setInt(i + 1, parametros[i]);
            }
            return comando.executeUpdate();
        }
    }

    public List<Tarefa> consultarPorLead(Lead lead) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "SELECT * FROM sdrtasks_tarefa "
                + "WHERE lead_id = ? "
                + "ORDER BY data_prevista";

        PreparedStatement comando = conexao.prepareStatement(sql);
        comando.setInt(1, lead.id());

        ResultSet resultado = comando.executeQuery();

        List<Tarefa> tarefas = montarLista(resultado);

        resultado.close();
        comando.close();
        conexao.close();

        return tarefas;
    } 

    public void deletarPorLead(Lead lead) throws Exception {

        Connection conexao = FabricaConexao.getConexaoMySQL();

        String sql = "DELETE FROM sdrtasks_tarefa "
                + "WHERE lead_id = ?";

        PreparedStatement comando
                = conexao.prepareStatement(sql);

        comando.setInt(1, lead.id());

        comando.executeUpdate();

        comando.close();
        conexao.close();
    }

    private List<Tarefa> consultarPorFiltro(String sql) throws Exception {
        Connection conexao = FabricaConexao.getConexaoMySQL();

        PreparedStatement comando = conexao.prepareStatement(sql);
        ResultSet resultado = comando.executeQuery();

        List<Tarefa> tarefas = montarLista(resultado);

        resultado.close();
        comando.close();
        conexao.close();

        return tarefas;
    }

    private List<Tarefa> montarLista(ResultSet resultado) throws Exception {
        List<Tarefa> tarefas = new ArrayList<>();

        while (resultado.next()) {
            tarefas.add(montarTarefa(resultado));
        }

        return tarefas;
    }

    private Tarefa montarTarefa(ResultSet resultado) throws Exception {
        return Tarefa.getBuilder()
                .comId(resultado.getInt("id"))
                .comLeadId(resultado.getInt("lead_id"))
                .comTipo(resultado.getString("tipo"))
                .comTitulo(resultado.getString("titulo"))
                .comDescricao(resultado.getString("descricao"))
                .comDataPrevista(resultado.getTimestamp("data_prevista"))
                .comDataConclusao(resultado.getTimestamp("data_conclusao"))
                .comStatus(resultado.getString("status"))
                .comTentativa(resultado.getInt("tentativa"))
                .comDataCriacao(resultado.getTimestamp("data_criacao"))
                .constroi();
    }
}
