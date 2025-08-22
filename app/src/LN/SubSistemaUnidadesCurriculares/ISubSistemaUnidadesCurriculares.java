package LN.SubSistemaUnidadesCurriculares;

import java.util.List;
import java.util.Map;

import LN.SubSistemaAlunos.Aluno;

public interface ISubSistemaUnidadesCurriculares {
    Map<String, Aluno> exibirAlunosSemTurno(String codUC);
    List<Turno> exibirTurnosUC(String codUC);
    boolean turnoDisponivel(String codUC, String codTurno);
    Turno alocarAlunoTurno(String codAluno, String codUC, String codTurno);
    List<UnidadeCurricular> exibirUnidadesCurriculares();
    Map<String, List<Aluno>> alocarAlunosAutomaticamente(List<String> codUCs);
    boolean registaAlunosPorUC(List<UnidadeCurricular> ucs, Map<String, List<String>> alunosPorUC);
}
