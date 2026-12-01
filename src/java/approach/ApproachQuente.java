package approach;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.Tarefa;

public class ApproachQuente implements Approach {

    @Override
    public List<Tarefa> criarTarefas(int leadId) {

        List<Tarefa> tarefas = new ArrayList<>();

        tarefas.add(Tarefa.getBuilder()
                .comLeadId(leadId)
                .comTipo("LIGACAO")
                .comTitulo("Realizar ligação")
                .comDescricao("Realizar primeiro contato por telefone")
                .comDataPrevista(dataPrevistaHoras(2))
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi());

        tarefas.add(Tarefa.getBuilder()
                .comLeadId(leadId)
                .comTipo("WHATSAPP")
                .comTitulo("Enviar mensagem no WhatsApp")
                .comDescricao("Continuar o contato pelo WhatsApp")
                .comDataPrevista(dataPrevista(1))
                .comStatus("AGUARDANDO")
                .comTentativa(1)
                .constroi());

        tarefas.add(Tarefa.getBuilder()
                .comLeadId(leadId)
                .comTipo("VIDEO_CHAMADA")
                .comTitulo("Agendar vídeo chamada")
                .comDescricao("Agendar apresentação por vídeo chamada")
                .comDataPrevista(dataPrevista(2))
                .comStatus("AGUARDANDO")
                .comTentativa(1)
                .constroi());

        return tarefas;
    }

    private Timestamp dataPrevista(int dias) {
        return Timestamp.valueOf(LocalDateTime.now().plusDays(dias));
    }

    private Timestamp dataPrevistaHoras(int horas) {
        return Timestamp.valueOf(LocalDateTime.now().plusHours(horas));
    }
}