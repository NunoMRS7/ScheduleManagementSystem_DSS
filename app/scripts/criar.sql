CREATE TABLE Politica (
    codPolitica INT PRIMARY KEY AUTO_INCREMENT,
    descricao TEXT NOT NULL,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE UnidadeCurricular (
    codUC VARCHAR(255) PRIMARY KEY,
    anoDeCurso VARCHAR(255) NOT NULL,
    anoCurricular INT NOT NULL,
    curso VARCHAR(255) NOT NULL,
    nome VARCHAR(255) NOT NULL,
    codPolitica INT,
    FOREIGN KEY (codPolitica) REFERENCES Politica(codPolitica)
);

CREATE TABLE Sala (
    codSala INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    capacidade INT NOT NULL
);

CREATE TABLE Turno (
    codTurno INT PRIMARY KEY AUTO_INCREMENT,
    diaDaSemana VARCHAR(50) NOT NULL,
    hora TIME NOT NULL,
    vagas INT NOT NULL,
    nome VARCHAR(255) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    codSala INT,
    codUnidadeCurricular VARCHAR(255),
    FOREIGN KEY (codSala) REFERENCES Sala(codSala),
    FOREIGN KEY (codUnidadeCurricular) REFERENCES UnidadeCurricular(codUC)
);

CREATE TABLE Horario (
    codHorario INT PRIMARY KEY AUTO_INCREMENT
);

CREATE TABLE HorarioTurno (
    codHorario INT,
    codTurno INT,
    PRIMARY KEY (codHorario, codTurno),
    FOREIGN KEY (codHorario) REFERENCES Horario(codHorario),
    FOREIGN KEY (codTurno) REFERENCES Turno(codTurno)
);

CREATE TABLE Aluno (
    codAluno VARCHAR(255) PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    estatuto VARCHAR(255) NULL,
    codHorario INT,
    FOREIGN KEY (codHorario) REFERENCES Horario(codHorario)
);

CREATE TABLE AlunoTurno (
    codAluno VARCHAR(255),
    codTurno INT,
    PRIMARY KEY (codAluno, codTurno),
    FOREIGN KEY (codAluno) REFERENCES Aluno(codAluno),
    FOREIGN KEY (codTurno) REFERENCES Turno(codTurno)
);

CREATE TABLE AlunoUnidadeCurricular (
    codAluno VARCHAR(255),
    codUC VARCHAR(255),
    PRIMARY KEY (codAluno, codUC),
    FOREIGN KEY (codAluno) REFERENCES Aluno(codAluno),
    FOREIGN KEY (codUC) REFERENCES UnidadeCurricular(codUC)
);
