package decorator;

import model.Tarefa;

public abstract class ConclusaoDecorator extends ConclusaoTarefa {
    protected final ConclusaoTarefa conclusaodecorator;

    public ConclusaoDecorator(ConclusaoTarefa conclusao) {
        this.conclusaodecorator = conclusao;
    }

    @Override
    public void concluir(Tarefa tarefa) throws Exception {
        conclusaodecorator.concluir(tarefa);
    }
}
