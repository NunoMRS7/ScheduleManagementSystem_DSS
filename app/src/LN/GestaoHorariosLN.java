package LN;

import java.util.*;

import LN.SubSistemaAlunos.Aluno;
import LN.SubSistemaAlunos.Horario;
import LN.SubSistemaAlunos.ISubSistemaAlunos;
import LN.SubSistemaAlunos.SubSistemaAlunos;
import LN.SubSistemaUnidadesCurriculares.ISubSistemaUnidadesCurriculares;
import LN.SubSistemaUnidadesCurriculares.SubSistemaUnidadesCurriculares;
import LN.SubSistemaUnidadesCurriculares.Turno;
import LN.SubSistemaUnidadesCurriculares.UnidadeCurricular;

public class GestaoHorariosLN implements IGestaoHorariosLN {
    private ISubSistemaAlunos subSistemaAlunos = new SubSistemaAlunos();
    private ISubSistemaUnidadesCurriculares subSistemaUnidadesCurriculares = new SubSistemaUnidadesCurriculares();

    @Override
    public Horario getHorario(String codAluno) {
        return subSistemaAlunos.getHorario(codAluno);
    }
    
    @Override
    public boolean horarioDisponivel(String codAluno) {
        return subSistemaAlunos.horarioDisponivel(codAluno);
    }
    
    @Override
    public boolean validaListaAlunos(List<Aluno> alunos) {
        return subSistemaAlunos.validaListaAlunos(alunos);
    }
    
    @Override
    public boolean registaListaAlunos(List<Aluno> alunos) {
        return subSistemaAlunos.registaListaAlunos(alunos);
    }
    
    @Override
    public Map<String, Aluno> exibirAlunosSemTurno(String codUC) {
        return subSistemaUnidadesCurriculares.exibirAlunosSemTurno(codUC);
    }
    
    @Override
    public List<Turno> exibirTurnosUC(String codUC) {
        return subSistemaUnidadesCurriculares.exibirTurnosUC(codUC);
    }
    
    @Override
    public boolean turnoDisponivel(String codUC, String codTurno) {
        return subSistemaUnidadesCurriculares.turnoDisponivel(codUC, codTurno);
    }
    
    @Override
    public Turno alocarAlunoTurno(String codAluno, String codUC, String codTurno) {
        return subSistemaUnidadesCurriculares.alocarAlunoTurno(codAluno, codUC, codTurno);
    }
    
    @Override
    public List<UnidadeCurricular> exibirUnidadesCurriculares() {
        return subSistemaUnidadesCurriculares.exibirUnidadesCurriculares();
    }
    
    @Override
    public Map<String, List<Aluno>> alocarAlunosAutomaticamente(List<String> codUCs) {
        return subSistemaUnidadesCurriculares.alocarAlunosAutomaticamente(codUCs);
    }

    @Override
    public boolean registaAlunosPorUC(List<UnidadeCurricular> ucs, Map<String, List<String>> alunosPorUC) {
        return subSistemaUnidadesCurriculares.registaAlunosPorUC(ucs, alunosPorUC);
    }
}
