package decorator;

import dao.ITarefaDAO;
import model.Tarefa;

public class ConclusaoTarefaSimples extends ConclusaoTarefa {
    private final ITarefaDAO tarefaDAO;

    public ConclusaoTarefaSimples(ITarefaDAO tarefaDAO) {
        this.tarefaDAO = tarefaDAO;
    }

    @Override
    public void concluir(Tarefa tarefa) throws Exception {
        tarefaDAO.concluir(tarefa);
    }
}

