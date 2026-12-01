package approach;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.Tarefa;

public class ApproachMorno implements Approach {

    @Override
    public List<Tarefa> criarTarefas(int leadId) {

        List<Tarefa> tarefas = new ArrayList<>();

        tarefas.add(Tarefa.getBuilder()
                .comLeadId(leadId)
                .comTipo("EMAIL")
                .comTitulo("Enviar e-mail")
                .comDescricao("Enviar e-mail de apresentação")
                .comDataPrevista(dataPrevista(1))
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi());

        tarefas.add(Tarefa.getBuilder()
                .comLeadId(leadId)
                .comTipo("LIGACAO")
                .comTitulo("Realizar ligação")
                .comDescricao("Tentar contato com o lead por telefone")
                .comDataPrevista(dataPrevista(2))
                .comStatus("AGUARDANDO")
                .comTentativa(1)
                .constroi());

        tarefas.add(Tarefa.getBuilder()
                .comLeadId(leadId)
                .comTipo("WHATSAPP")
                .comTitulo("Enviar mensagem no WhatsApp")
                .comDescricao("Tentar contato com o lead pelo WhatsApp")
                .comDataPrevista(dataPrevista(4))
                .comStatus("AGUARDANDO")
                .comTentativa(1)
                .constroi());

        return tarefas;
    }

    private Timestamp dataPrevista(int dias) {
        return Timestamp.valueOf(LocalDateTime.now().plusDays(dias));
    }
}
