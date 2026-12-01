package decorator;

import model.Tarefa;

public abstract class ConclusaoTarefa {
    public abstract void concluir(Tarefa tarefa) throws Exception;
}

