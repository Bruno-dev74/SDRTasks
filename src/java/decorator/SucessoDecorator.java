package decorator;

import dao.ITarefaDAO;
import model.Tarefa;

public class SucessoDecorator extends ConclusaoDecorator {
    private final ITarefaDAO tarefaDAO;

    public SucessoDecorator(ConclusaoTarefa conclusao, ITarefaDAO tarefaDAO) {
        super(conclusao);
        this.tarefaDAO = tarefaDAO;
    }

    @Override
    public void concluir(Tarefa tarefa) throws Exception {
        super.concluir(tarefa);
        tarefaDAO.dispensarRestantes(tarefa);
    }
}


