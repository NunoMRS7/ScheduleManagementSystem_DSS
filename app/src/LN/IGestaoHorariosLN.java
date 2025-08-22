package LN;

import java.util.List;
import java.util.Map;

import LN.SubSistemaAlunos.Aluno;
import LN.SubSistemaAlunos.Horario;
import LN.SubSistemaUnidadesCurriculares.Turno;
import LN.SubSistemaUnidadesCurriculares.UnidadeCurricular;

public interface IGestaoHorariosLN {
    Horario getHorario(String codAluno);
    boolean horarioDisponivel(String codAluno);
    boolean validaListaAlunos(List<Aluno> alunos);
    boolean registaListaAlunos(List<Aluno> alunos);
    Map<String, Aluno> exibirAlunosSemTurno(String codUC);
    List<Turno> exibirTurnosUC(String codUC);
    boolean turnoDisponivel(String codUC, String codTurno);
    Turno alocarAlunoTurno(String codAluno, String codUC, String codTurno);
    List<UnidadeCurricular> exibirUnidadesCurriculares();
    Map<String, List<Aluno>> alocarAlunosAutomaticamente(List<String> codUCs);
    boolean registaAlunosPorUC(List<UnidadeCurricular> ucs, Map<String, List<String>> alunosPorUC);
}
