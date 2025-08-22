package LN.SubSistemaUnidadesCurriculares;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DL.UnidadeCurricularDAO;
import LN.SubSistemaAlunos.Aluno;

public class SubSistemaUnidadesCurriculares implements ISubSistemaUnidadesCurriculares {
    private UnidadeCurricularDAO unidadeCurricularDAO = new UnidadeCurricularDAO();

    @Override
    public Map<String, Aluno> exibirAlunosSemTurno(String codUC) {
        UnidadeCurricular uc = this.unidadeCurricularDAO.get(codUC);
        return uc.exibirAlunosSemTurno();
    }

    @Override
    public List<Turno> exibirTurnosUC(String codUC) {
        return this.unidadeCurricularDAO.get(codUC).exibirTurnosUC();
    }

    @Override
    public boolean turnoDisponivel(String codUC, String codTurno) {
        UnidadeCurricular uc = this.unidadeCurricularDAO.get(codUC);
        return uc.turnoDisponivel(codTurno);
    }

    @Override
    public Turno alocarAlunoTurno(String codAluno, String codUC, String codTurno) {
        UnidadeCurricular uc = this.unidadeCurricularDAO.get(codUC);
        return uc.alocarAlunoTurno(codAluno, codTurno);
    }

    @Override
    public List<UnidadeCurricular> exibirUnidadesCurriculares() {
        return this.unidadeCurricularDAO.values();
    }

    @Override
    public Map<String, List<Aluno>> alocarAlunosAutomaticamente(List<String> codUCs) {
        Map<String, List<Aluno>> alunosAlocados = new HashMap<>();

        for (UnidadeCurricular uc : this.unidadeCurricularDAO.values()) {
            boolean seguePolitica = codUCs.contains(uc.getCodUC());
            alunosAlocados.put(uc.getCodUC(), uc.alocarAlunosAutomaticamente(seguePolitica));
        }

        return alunosAlocados;
    }

    @Override
    public boolean registaAlunosPorUC(List<UnidadeCurricular> ucs, Map<String, List<String>> alunosPorUC) {
        for (UnidadeCurricular uc : ucs) {
            this.unidadeCurricularDAO.put(uc.getCodUC(), uc);
            uc.registaAlunos(alunosPorUC.get(uc.getCodUC()));
        }

        return true;
    }
}
