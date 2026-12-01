-- SDRTasks - Estrutura do banco e serviços fictícios
CREATE DATABASE IF NOT EXISTS sdrtasks DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sdrtasks;
SET NAMES utf8mb4;


CREATE TABLE IF NOT EXISTS `sdrtasks_servico` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `categoria` varchar(80) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `descricao` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `modalidade` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `valor_mensal` decimal(10,2) DEFAULT NULL,
  `valor_implantacao` decimal(10,2) DEFAULT NULL,
  `prazo_implantacao_dias` int DEFAULT NULL,
  `ativo` tinyint(1) DEFAULT '1',
  `data_criacao` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `sdrtasks_lead` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `empresa` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(120) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `telefone` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `linkedin` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `temperatura` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `status` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `servico_id` int DEFAULT NULL,
  `data_criacao` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `servico_id` (`servico_id`),
  CONSTRAINT `sdrtasks_lead_ibfk_1` FOREIGN KEY (`servico_id`) REFERENCES `sdrtasks_servico` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `sdrtasks_tarefa` (
  `id` int NOT NULL AUTO_INCREMENT,
  `lead_id` int NOT NULL,
  `tipo` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `titulo` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `descricao` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `data_prevista` datetime DEFAULT NULL,
  `data_conclusao` datetime DEFAULT NULL,
  `status` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `tentativa` int DEFAULT '1',
  `data_criacao` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `lead_id` (`lead_id`),
  CONSTRAINT `sdrtasks_tarefa_ibfk_1` FOREIGN KEY (`lead_id`) REFERENCES `sdrtasks_lead` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT IGNORE INTO sdrtasks_servico
(id, nome, categoria, descricao, modalidade, valor_mensal, valor_implantacao, prazo_implantacao_dias, ativo, data_criacao)
VALUES
(1, 'ERP Cloud', 'ERP', 'ERP fictício em nuvem', 'Cloud', 499.90, 1500.00, 15, 1, '2026-03-01 10:00:00'),
(2, 'CRM Vendas', 'CRM', 'CRM para equipes comerciais', 'Cloud', 299.90, 800.00, 7, 1, '2026-03-01 10:00:00'),
(3, 'CRM Helpdesk', 'CRM', 'CRM para atendimento e telefonia', 'Cloud', 399.90, 1000.00, 10, 1, '2026-03-01 10:00:00');
