package decorator;

import dao.ITarefaDAO;
import model.Tarefa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ConclusaoTarefaTest {

    @Mock
    ITarefaDAO tarefaDAO;

    @InjectMocks
    ConclusaoTarefaSimples conclusaoTarefaSimples;

    @BeforeEach
    void iniciarMocks() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Concluir tarefa")
    void testeConcluirTarefa() throws Exception {

        //Arrange
        Tarefa tarefa = Tarefa.getBuilder()
                .comId(1)
                .comLeadId(1)
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi();

        //Act
        conclusaoTarefaSimples.concluir(tarefa);

        //Assert
        verify(tarefaDAO, times(1)).concluir(tarefa);
    }

    @Test
    @DisplayName("Erro ao concluir tarefa")
    void testeErroConclusao() throws Exception {

        //Arrange
        Tarefa tarefa = Tarefa.getBuilder()
                .comId(1)
                .comLeadId(1)
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi();

        doThrow(new Exception("Erro ao concluir tarefa"))
                .when(tarefaDAO).concluir(tarefa);

        //Act
        Exception erro = assertThrows(Exception.class, () -> {
            conclusaoTarefaSimples.concluir(tarefa);
        });

        //Assert
        assertEquals("Erro ao concluir tarefa", erro.getMessage());
    }

    @Test
    @DisplayName("Fechar negocio e dispensar outras tarefas")
    void testeConclusaoSucesso() throws Exception {

        //Arrange
        Tarefa tarefa = Tarefa.getBuilder()
                .comId(1)
                .comLeadId(1)
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi();

        ConclusaoTarefa conclusao = new SucessoDecorator(
                conclusaoTarefaSimples, tarefaDAO);

        //Act
        conclusao.concluir(tarefa);

        //Assert
        verify(tarefaDAO, times(1)).concluir(tarefa);
        verify(tarefaDAO, times(1)).dispensarRestantes(tarefa);
        verify(tarefaDAO, never()).avancarTentativa(tarefa);
    }

    @Test
    @DisplayName("Nao dispensar tarefas se ocorrer um erro")
    void testeErroSucesso() throws Exception {

        //Arrange
        Tarefa tarefa = Tarefa.getBuilder()
                .comId(1)
                .comLeadId(1)
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi();

        ConclusaoTarefa conclusao = new SucessoDecorator(
                conclusaoTarefaSimples, tarefaDAO);

        doThrow(new Exception("Erro ao concluir tarefa"))
                .when(tarefaDAO).concluir(tarefa);

        //Act
        Exception erro = assertThrows(Exception.class, () -> {
            conclusao.concluir(tarefa);
        });

        //Assert
        assertEquals("Erro ao concluir tarefa", erro.getMessage());
        verify(tarefaDAO, never()).dispensarRestantes(tarefa);
    }

    @Test
    @DisplayName("Liberar proxima tentativa")
    void testeConclusaoInsucesso() throws Exception {

        //Arrange
        Tarefa tarefa = Tarefa.getBuilder()
                .comId(1)
                .comLeadId(1)
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi();

        ConclusaoTarefa conclusao = new InsucessoDecorator(
                conclusaoTarefaSimples, tarefaDAO);

        //Act
        conclusao.concluir(tarefa);

        //Assert
        verify(tarefaDAO, times(1)).concluir(tarefa);
        verify(tarefaDAO, times(1)).avancarTentativa(tarefa);
        verify(tarefaDAO, never()).dispensarRestantes(tarefa);
    }

    @Test
    @DisplayName("Nao avancar tentativa se ocorrer um erro")
    void testeErroInsucesso() throws Exception {

        //Arrange
        Tarefa tarefa = Tarefa.getBuilder()
                .comId(1)
                .comLeadId(1)
                .comStatus("PENDENTE")
                .comTentativa(1)
                .constroi();

        ConclusaoTarefa conclusao = new InsucessoDecorator(
                conclusaoTarefaSimples, tarefaDAO);

        doThrow(new Exception("Erro ao concluir tarefa"))
                .when(tarefaDAO).concluir(tarefa);

        //Act
        Exception erro = assertThrows(Exception.class, () -> {
            conclusao.concluir(tarefa);
        });

        //Assert
        assertEquals("Erro ao concluir tarefa", erro.getMessage());
        verify(tarefaDAO, never()).avancarTentativa(tarefa);
    }
}