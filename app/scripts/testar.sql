-- Consultar os alunos inscritos em uma Unidade Curricular específica
SELECT a.nome AS Aluno, uc.nome AS UnidadeCurricular
FROM Aluno a
JOIN AlunoUnidadeCurricular auc ON a.codAluno = auc.codAluno
JOIN UnidadeCurricular uc ON auc.codUC = uc.codUC
WHERE uc.nome = 'Algoritmos';

-- Obter os horários associados a cada aluno
SELECT a.nome AS Aluno, h.codHorario AS Horario
FROM Aluno a
JOIN Horario h ON a.codHorario = h.codHorario;

-- Listar os turnos teóricos disponíveis, ordenados por dia e hora
SELECT t.nome AS Turno, t.diaDaSemana, t.hora
FROM Turno t
JOIN Teorica te ON t.codTurno = te.codTurno
ORDER BY t.diaDaSemana, t.hora;

-- Verificar a lotação e tipo de cada turno
SELECT t.nome AS Turno, t.tipo, t.vagas, s.nome AS Sala
FROM Turno t
JOIN Sala s ON t.codSala = s.codSala;

-- Obter as políticas e suas Unidades Curriculares associadas
SELECT p.nome AS Politica, uc.nome AS UnidadeCurricular
FROM Politica p
JOIN UnidadeCurricular uc ON p.codPolitica = uc.codPolitica;

-- Listar os alunos e os turnos nos quais estão inscritos
SELECT a.nome AS Aluno, t.nome AS Turno
FROM Aluno a
JOIN AlunoTurno at ON a.codAluno = at.codAluno
JOIN Turno t ON at.codTurno = t.codTurno;

-- Identificar os horários e turnos associados
SELECT h.codHorario AS Horario, t.nome AS Turno
FROM Horario h
JOIN HorarioTurnos ht ON h.codHorario = ht.codHorario
JOIN Turno t ON ht.codTurno = t.codTurno;
