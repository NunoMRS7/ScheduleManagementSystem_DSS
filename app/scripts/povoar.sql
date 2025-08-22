-- Dados para a tabela Politica
INSERT INTO Politica (codPolitica, nome, descricao) VALUES (1, 'Priorizar Estudantes com Estatuto', 'Estudantes com estatuto têm prioridade')
    ON DUPLICATE KEY UPDATE descricao = VALUES(descricao), nome = VALUES(nome);
INSERT INTO Politica (codPolitica, nome, descricao) VALUES (2, 'Minimizar Número de Docentes', 'Os turnos são preenchidos na sua totalidade, minimizando o número de docentes')
    ON DUPLICATE KEY UPDATE descricao = VALUES(descricao), nome = VALUES(nome);
INSERT INTO Politica (codPolitica, nome, descricao) VALUES (3, 'Distribuir Equitativamente', 'Os alunos são distribuídos equitativamente pelos turnos')
    ON DUPLICATE KEY UPDATE descricao = VALUES(descricao), nome = VALUES(nome);

-- Dados para a tabela Sala
INSERT INTO Sala VALUES (1, 'CP1 - 0.08', 30);
INSERT INTO Sala VALUES (2, 'CP1 - 1.22', 25);
INSERT INTO Sala VALUES (3, 'CP7 - 0.11', 40);
INSERT INTO Sala VALUES (4, 'CP7 - 1.09', 100);
INSERT INTO Sala VALUES (5, 'CP2 - 0.03', 20);
INSERT INTO Sala VALUES (6, 'CP2 - 2.12', 15);
INSERT INTO Sala VALUES (7, 'CP7 - A1', 35);
INSERT INTO Sala VALUES (8, 'CP3 - 0.01', 50);
INSERT INTO Sala VALUES (9, 'CP3 - 1.05', 45);
INSERT INTO Sala VALUES (10, 'CP4 - 0.02', 60);
INSERT INTO Sala VALUES (11, 'CP4 - 1.10', 55);
INSERT INTO Sala VALUES (12, 'CP5 - 0.03', 35);

-- Dados para a tabela Turno
INSERT INTO Turno VALUES (1, 'Segunda-feira', '08:00:00', 10, 'T1', 'Teorica', 1, 'J305N2');
INSERT INTO Turno VALUES (2, 'Segunda-feira', '08:00:00', 55, 'T1', 'Teorica', 3, 'J304N3');
INSERT INTO Turno VALUES (3, 'Quarta-feira', '14:00:00', 0, 'PL1', 'PraticaLaboratorial', 2, 'J305N2');
INSERT INTO Turno VALUES (4, 'Quinta-feira', '16:00:00', 15, 'TP1', 'TeoricoPratica', 6, 'J304N3');
INSERT INTO Turno VALUES (5, 'Sexta-feira', '08:00:00', 0, 'T1', 'Teorica', 3, 'J305N2');
INSERT INTO Turno VALUES (6, 'Sábado', '09:00:00', 15, 'TP1', 'TeoricoPratica', 6, 'J304N3');
INSERT INTO Turno VALUES (7, 'Domingo', '18:00:00', 0, 'T1', 'Teorica', 4, 'J305N2');
INSERT INTO Turno VALUES (8, 'Segunda-feira', '09:00:00', 10, 'T1', 'Teorica', 8, 'J305N2');
INSERT INTO Turno VALUES (9, 'Terça-feira', '11:00:00', 25, 'T1', 'Teorica', 9, 'J304N3');
INSERT INTO Turno VALUES (10, 'Quarta-feira', '15:00:00', 20, 'T1', 'Teorica', 10, 'J305N3');
INSERT INTO Turno VALUES (11, 'Quinta-feira', '17:00:00', 15, 'T1', 'Teorica', 11, 'J304N4');
INSERT INTO Turno VALUES (12, 'Sexta-feira', '09:00:00', 35, 'T1', 'Teorica', 12, 'J301N1');
INSERT INTO Turno VALUES (13, 'Sábado', '10:00:00', 15, 'T1', 'Teorica', 8, 'J302N1');
INSERT INTO Turno VALUES (14, 'Segunda-feira', '10:00:00', 10, 'T2', 'Teorica', 8, 'J305N2');
INSERT INTO Turno VALUES (15, 'Terça-feira', '12:00:00', 25, 'T2', 'Teorica', 9, 'J304N3');
INSERT INTO Turno VALUES (16, 'Quarta-feira', '16:00:00', 20, 'T2', 'Teorica', 10, 'J305N3');
INSERT INTO Turno VALUES (17, 'Quinta-feira', '18:00:00', 15, 'T2', 'Teorica', 11, 'J304N4');
INSERT INTO Turno VALUES (18, 'Sexta-feira', '10:00:00', 35, 'T2', 'Teorica', 12, 'J301N1');
INSERT INTO Turno VALUES (19, 'Sábado', '11:00:00', 15, 'T2', 'Teorica', 8, 'J302N1');
INSERT INTO Turno VALUES (20, 'Segunda-feira', '11:00:00', 10, 'T3', 'Teorica', 8, 'J305N2');
INSERT INTO Turno VALUES (21, 'Terça-feira', '13:00:00', 25, 'T3', 'Teorica', 9, 'J304N3');
INSERT INTO Turno VALUES (22, 'Quarta-feira', '17:00:00', 20, 'T3', 'Teorica', 10, 'J305N3');
INSERT INTO Turno VALUES (23, 'Quinta-feira', '19:00:00', 15, 'T3', 'Teorica', 11, 'J304N4');
INSERT INTO Turno VALUES (24, 'Sexta-feira', '11:00:00', 35, 'T3', 'Teorica', 12, 'J301N1');
INSERT INTO Turno VALUES (25, 'Sábado', '12:00:00', 15, 'T3', 'Teorica', 8, 'J302N1');
INSERT INTO Turno VALUES (26, 'Segunda-feira', '12:00:00', 20, 'T4', 'Teorica', 8, 'J305N2');
INSERT INTO Turno VALUES (27, 'Terça-feira', '14:00:00', 25, 'T4', 'Teorica', 9, 'J304N3');
INSERT INTO Turno VALUES (28, 'Quarta-feira', '18:00:00', 20, 'T4', 'Teorica', 10, 'J305N3');
INSERT INTO Turno VALUES (29, 'Quinta-feira', '20:00:00', 15, 'T4', 'Teorica', 11, 'J304N4');
INSERT INTO Turno VALUES (30, 'Sexta-feira', '12:00:00', 35, 'T4', 'Teorica', 12, 'J301N1');
INSERT INTO Turno VALUES (31, 'Sábado', '13:00:00', 15, 'T4', 'Teorica', 8, 'J302N1');
