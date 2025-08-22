package LN.SubSistemaAlunos;

import java.util.List;

import DL.AlunoDAO;

public class SubSistemaAlunos implements ISubSistemaAlunos {
    private AlunoDAO alunoDAO = new AlunoDAO();

    @Override
    public Horario getHorario(String codAluno) {
        return alunoDAO.get(codAluno).getHorario();
    }

    @Override
    public boolean horarioDisponivel(String codAluno) {
        return !alunoDAO.get(codAluno).getHorario().getTurnos().isEmpty();
    }

    @Override
    public boolean validaListaAlunos(List<Aluno> alunos) {
        for (Aluno aluno : alunos) {
            if (aluno.getCodAluno() == null || aluno.getNome().isEmpty()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public boolean registaListaAlunos(List<Aluno> alunos) {
        for (Aluno aluno : alunos) {
            this.alunoDAO.put(aluno.getCodAluno(), aluno);
        }

        return true;
    }
}
