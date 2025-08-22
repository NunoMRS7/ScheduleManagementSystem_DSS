package UI.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import LN.SubSistemaAlunos.Aluno;
import LN.SubSistemaAlunos.Horario;
import LN.SubSistemaUnidadesCurriculares.Politica;
import LN.SubSistemaUnidadesCurriculares.UnidadeCurricular;

public class CSVReader {
    public List<Aluno> readAlunos(String filePath) throws IOException {
        List<Aluno> alunos = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        br.readLine();
        while ((line = br.readLine()) != null) {
            String[] values = line.split(";");
            String codAluno = values[11];
            String nome = values[12];
            String estatuto;
            try {
                estatuto = values[15];
            } catch (ArrayIndexOutOfBoundsException e) {
                estatuto = null;
            }
            Horario horario = new Horario();
            Aluno aluno = new Aluno(codAluno, nome, estatuto, horario);
            alunos.add(aluno);
        }
        br.close();
        return alunos;
    }

    public Map<String, List<String>> readAlunosPorUC(String filePath) throws IOException {
        Map<String, List<String>> alunosPorUC = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        br.readLine();
        while ((line = br.readLine()) != null) {
            String[] values = line.split(";");
            String codUC = values[7];
            String codAluno = values[11];
            alunosPorUC.computeIfAbsent(codUC, k -> new ArrayList<>()).add(codAluno);
        }
        br.close();
        return alunosPorUC;
    }

    public List<UnidadeCurricular> readUnidadesCurriculares(String filePath) throws IOException {
        List<UnidadeCurricular> unidadesCurriculares = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        br.readLine();
        while ((line = br.readLine()) != null) {
            String[] values = line.split(";");
            String codUC = values[7];
            String nome = values[8];
            String curso = values[4];
            int anoCurricular = Integer.parseInt(values[6]);
            String anoDeCurso = values[0];
            Politica politica = new Politica();
            UnidadeCurricular uc = new UnidadeCurricular(codUC, nome, curso, anoCurricular, anoDeCurso, politica);
            unidadesCurriculares.add(uc);
        }
        br.close();
        return unidadesCurriculares;
    }
}
