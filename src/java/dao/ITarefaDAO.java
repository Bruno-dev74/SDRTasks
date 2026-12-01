package dao;

import model.Tarefa;

public interface ITarefaDAO {
    Tarefa consultarPorId(int id) throws Exception;
    void concluir(Tarefa tarefa) throws Exception;
    void dispensarRestantes(Tarefa tarefa) throws Exception;
    void avancarTentativa(Tarefa tarefa) throws Exception;
}
