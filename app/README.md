```
├── README.md
├── data
│   ├── alunos_excerto.csv
│   └── alunos_total_corrigido.csv
├── scripts
│   ├── criar.sql
│   ├── povoar.sql
│   └── testar.sql
└── src
    ├── DL
    │   ├── AlunoDAO.java
    │   ├── DAOConfig.java
    │   ├── TurnoDAO.java
    │   └── UnidadeCurricularDAO.java
    ├── LN
    │   ├── GestaoHorariosLN.java
    │   ├── IGestaoHorariosLN.java
    │   ├── SubSistemaAlunos
    │   │   ├── Aluno.java
    │   │   ├── Horario.java
    │   │   ├── ISubSistemaAlunos.java
    │   │   └── SubSistemaAlunos.java
    │   └── SubSistemaUnidadesCurriculares
    │       ├── ISubSistemaUnidadesCurriculares.java
    │       ├── Politica.java
    │       ├── Sala.java
    │       ├── SubSistemaUnidadesCurriculares.java
    │       ├── Turno.java
    │       └── UnidadeCurricular.java
    ├── Main.java
    ├── UI
    │   ├── Menu.java
    │   └── utils
    │       └── CSVReader.java
    └── lib
       └── mysql-connector-java-8.0.22.jar
```

To run the project:
```
cd src/

javac -d out $(find . -name "*.java")

java -cp "out:lib/mysql-connector-java-8.0.22.jar" Main
```
