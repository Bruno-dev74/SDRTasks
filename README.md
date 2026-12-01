# SDRTasks

Projeto acadêmico da disciplina de Padrões de Projeto – Engenharia de Software (M1 e M2).

## Sobre o projeto

O SDRTasks é um sistema de gerenciamento de leads. A proposta é organizar as tentativas de contato de um SDR, gerando automaticamente atividades de acordo com a temperatura do lead (frio, morno ou quente).

## Funcionalidades

### M1

- Cadastro, consulta, edição e exclusão de leads.
- Consulta dos serviços associados aos leads.
- Geração automática de atividades conforme a temperatura do lead.
- Consulta e acompanhamento das atividades.

### M2

- Conclusão de atividades informando sucesso ou insucesso no contato.
- Em caso de sucesso, as atividades restantes são dispensadas.
- Em caso de insucesso, a próxima atividade cadastrada é liberada e o número da tentativa é atualizado, caso exista uma próxima atividade.
- Consulta de leads e atividades por uma API REST.
- Teste automatizados.

### Status das atividades

| Status | Descrição |
| `PENDENTE` | Atividade disponível para execução. |
| `AGUARDANDO` | Atividade que aguarda a tentativa anterior. |
| `CONCLUIDA` | Atividade realizada. |
| `NAO_NECESSARIO` | Atividade dispensada após sucesso no contato. |

## Tecnologias

- Java 21
- Java Servlet, JSP, HTML, CSS e JavaScript
- MySQL e JDBC
- Apache Tomcat e Ant
- NetBeans
- Gson
- JUnit 5 e Mockito
- Astah

## Padrões de projeto

| Padrão | Aplicação no sistema |
| --- | --- |
| Factory | `ApproachFactory` seleciona a abordagem conforme a temperatura do lead. |
| Builder | Construção dos objetos `Lead`, `Tarefa` e `Servico`. |
| Command | `ICommand` define o contrato das ações executadas pelos controllers. |
| Decorator | Adiciona comportamentos à conclusão de tarefas conforme o resultado do contato, sem utilizar framework. |

O Decorator utiliza a classe abstrata `ConclusaoTarefa`, o componente `ConclusaoTarefaSimples`, a classe abstrata `ConclusaoDecorator` e os decoradores concretos `SucessoDecorator` e `InsucessoDecorator`.

## SOLID e Calistenia de Objetos

- **DIP:** os decoradores dependem da interface `ITarefaDAO`, em vez de depender diretamente da classe `TarefaDAO`.
- **Liskov:** os componentes de conclusão utilizam o mesmo contrato `concluir(Tarefa tarefa)`, permitindo sua substituição sem alterar a chamada realizada pelo controller.
- **Responsabilidade única:** separação entre controllers, service, decoradores e persistência.
- **Calistenia de Objetos:** aplicação onde aplicável das regras, com métodos menores, nomes descritivos, redução de condicionais aninhadas e substituição de `else` por retornos antecipados nos métodos revisados da M2.

## API REST

A API foi implementada utilizando Servlets e Gson, mantendo a estrutura do projeto. As consultas retornam dados no formato JSON.

| Método | Endpoint | Descrição |
| GET | `/api/leads` | Consulta todos os leads. |
| GET | `/api/leads/{id}` | Consulta um lead pelo identificador. |
| GET | `/api/leads/{id}/tarefas` | Consulta as atividades de um lead. |

Exemplo de acesso local:

```text
http://localhost:8080/SDRTasks/api/leads
```

A API utiliza os códigos HTTP 200, 400, 404 e 500 conforme o resultado da requisição.

## Testes automatizados

Os testes estão em `test/decorator/ConclusaoTarefaTest.java`. Foram implementados utilizando JUnit 5, Mockito e o padrão AAA (Arrange, Act, Assert), com cenários positivos e negativos.

| Classe testada | Cenários |
| `ConclusaoTarefaSimples` | Conclusão normal e falha na conclusão. |
| `SucessoDecorator` | Dispensa das atividades restantes e falha na conclusão. |
| `InsucessoDecorator` | Liberação da próxima tentativa e falha na conclusão. |

Os testes utilizam um DAO simulado e não dependem de uma conexão com o MySQL.

Para executar, utilize o target `executar-testes` do `build.xml` no NetBeans ou execute na raiz do projeto:

```bash
ant executar-testes
```

Dependências de teste: JUnit Platform Console Standalone 1.11.3, Mockito Core 5.14.2, Byte Buddy e Byte Buddy Agent 1.15.4 e Objenesis 3.3.

## Diagramas UML

A documentação da M2 foi elaborada no Astah e contempla o diagrama de classes do Decorator e os diagramas de sequência de conclusão com sucesso e insucesso.


## Como executar

1. Abra o projeto SDRTasks no NetBeans com o JDK 21.
2. Configure um servidor Apache Tomcat compatível com `javax.servlet` (por exemplo, Tomcat 9).
3. Configure o banco MySQL `sdrtasks`, com as tabelas `sdrtasks_lead`, `sdrtasks_servico` e `sdrtasks_tarefa`, utilizando o esquema original do projeto. Cadastre os serviços necessários.
4. Configure a conexão em `src/java/util/FabricaConexao.java` com os dados do ambiente local.
5. Ajuste as referências das bibliotecas nas propriedades do projeto, caso os caminhos sejam diferentes no computador utilizado.
6. Execute **Clean and Build** e depois **Run**.

As bibliotecas de produção são MySQL Connector/J 9.2.0 e Gson 2.11.0. O projeto também utiliza bibliotecas específicas de teste, descritas abaixo.


## Configuração do banco de dados

O arquivo `banco.sql`, disponível na raiz do projeto, contém a estrutura do banco de dados e os serviços fictícios cadastrados.

Por segurança, a senha do MySQL não está armazenada no código-fonte. Para configurar a conexão, execute o seguinte comando no CMD do Windows:

```cmd
setx SDRTASKS_DB_PASSWORD "SUA_SENHA_MYSQL"
```

**Configurações da conexão:**

- Servidor: localhost
- Porta: 3306
- Banco de dados: sdrtasks
- Usuário: root
- Senha (precisar setar): SDRTASKS_DB_PASSWORD
