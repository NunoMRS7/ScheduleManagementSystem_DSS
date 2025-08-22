package LN.SubSistemaAlunos;

import java.util.List;

public interface ISubSistemaAlunos {
    Horario getHorario(String codAluno);
    boolean horarioDisponivel(String codAluno);
    boolean validaListaAlunos(List<Aluno> alunos);
    boolean registaListaAlunos(List<Aluno> alunos);
}
