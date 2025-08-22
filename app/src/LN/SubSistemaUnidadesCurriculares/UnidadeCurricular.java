package LN.SubSistemaUnidadesCurriculares;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DL.AlunoDAO;
import DL.TurnoDAO;
import LN.SubSistemaAlunos.Aluno;

public class UnidadeCurricular {
    private String codUC;
    private String nome;
    private String curso;
    private int anoCurricular;
    private String anoDeCurso;
    private Politica politica;
    private AlunoDAO alunoDAO = new AlunoDAO();
    private TurnoDAO turnoDAO = new TurnoDAO();

    public UnidadeCurricular(String codUC, String nome, String curso, int anoCurricular, String anoDeCurso, Politica politica) {
        this.codUC = codUC;
        this.nome = nome;
        this.curso = curso;
        this.anoCurricular = anoCurricular;
        this.anoDeCurso = anoDeCurso;
        this.politica = politica;
    }

    public String getCodUC() {
        return codUC;
    }

    public void setCodUC(String codUC) {
        this.codUC = codUC;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getAnoCurricular() {
        return anoCurricular;
    }

    public void setAnoCurricular(int anoCurricular) {
        this.anoCurricular = anoCurricular;
    }

    public String getAnoDeCurso() {
        return anoDeCurso;
    }

    public void setAnoDeCurso(String anoDeCurso) {
        this.anoDeCurso = anoDeCurso;
    }

    public Politica getPolitica() {
        return politica;
    }

    public void setPolitica(Politica politica) {
        this.politica = politica;
    }
  
    public Turno alocarAlunoTurno(String codAluno, String codTurno) {
	    Aluno aluno = this.alunoDAO.get(codAluno);
	    Turno turno = this.turnoDAO.get(codTurno);
	    turno.alocarAluno(codAluno);
        this.turnoDAO.put(codTurno, turno);
	    aluno.adicionaTurnoHorario(codTurno);
	    return turno;
    }

    public boolean turnoDisponivel(String codTurno) {
        Turno turno = this.turnoDAO.get(codTurno);
        return turno.turnoDisponivel();
    }

    public Map<String, Aluno> exibirAlunosSemTurno() {
        Map<String, Aluno> alunosComTurno = new HashMap<>();
        List<Turno> turnos = this.turnoDAO.getTurnosPorUC(this.codUC);

        for (Turno turno : turnos) {
            List<Aluno> alunos = turno.getAlunos();
            

            for (Aluno aluno : alunos) {
                String codAluno = aluno.getCodAluno();
                alunosComTurno.put(codAluno, aluno);
            }
        }

        Map<String, Aluno> alunosSemTurno = new HashMap<>();
        List<Aluno> alunos = this.alunoDAO.getAlunosPorUC(this.codUC);

        for (Aluno aluno : alunos) {
            String codAluno = aluno.getCodAluno();
            if (!alunosComTurno.containsKey(codAluno)) {
                alunosSemTurno.put(codAluno, aluno);
            }
        }

        return alunosSemTurno;
    }

    public List<Turno> exibirTurnosUC() {
        return this.turnoDAO.getTurnosPorUC(this.codUC);
    }

    public List<Aluno> alocarAlunosAutomaticamente(boolean seguePolitica) {
        List<Aluno> alunos = this.alunoDAO.getAlunosPorUC(this.codUC);
        List<Turno> turnos = this.turnoDAO.getTurnosPorUC(this.codUC);

        if (!seguePolitica) return alocaAlunoSemPolitica(alunos, turnos);
        
        String nomePolitica = this.politica.getNome();
        
        if (nomePolitica.equals("Priorizar Estudantes com Estatuto")) return alocaAlunosComEstatutoPrimeiro(alunos, turnos);
        if (nomePolitica.equals("Minimizar Número de Docentes")) return alocaAlunosMinimizarDocentes(alunos, turnos);
        if (nomePolitica.equals("Distribuir Equitativamente")) return alocaAlunosDistribuicaoEquitativa(alunos, turnos);

        return new ArrayList<>();
    }

    private void alocaAluno(Aluno a, Turno t) {
        t.alocarAluno(a.getCodAluno());
        this.turnoDAO.put(t.getCodTurno(), t);
        a.adicionaTurnoHorario(t.getCodTurno());
    }

    private List<Aluno> alocaAlunoSemPolitica(List<Aluno> alunos, List<Turno> turnos) {
        List<Aluno> alunosAlocados = new ArrayList<>();
        for (Aluno aluno : alunos) {
            for (Turno turno : turnos) {
                if (turno.turnoDisponivel() && aluno.espacoDisponivel(turno.getDiaDaSemana(), turno.getHora())) {
                    alocaAluno(aluno, turno);
                    alunosAlocados.add(aluno);

                    break;
                }
            }
        }

        return alunosAlocados;
    }

    private List<Aluno> alocaAlunosComEstatutoPrimeiro(List<Aluno> alunos, List<Turno> turnos) {
        alunos.sort((a1, a2) -> {
            if (a1.getEstatuto() != null) return -1;
            else if (a2.getEstatuto() != null) return 1;
            else return 0;
        });
        
        List<Aluno> alunosAlocados = new ArrayList<>();
        for (Aluno aluno : alunos) {
            for (Turno turno : turnos) {
                if (turno.turnoDisponivel() && aluno.espacoDisponivel(turno.getDiaDaSemana(), turno.getHora())) {
                    alocaAluno(aluno, turno);
                    alunosAlocados.add(aluno);
                    break;
                }
            }
        }

        return alunosAlocados;
    }

    private List<Aluno> alocaAlunosMinimizarDocentes(List<Aluno> alunos, List<Turno> turnos) {
        List<Aluno> alunosAlocados = new ArrayList<>();
        for (Turno turno : turnos) {
            for (Aluno aluno : alunos) {
                if (alunosAlocados.contains(aluno)) {
                    continue;
                }
                if (!turno.turnoDisponivel()) {
                    break;
                }                
                if (aluno.espacoDisponivel(turno.getDiaDaSemana(), turno.getHora())) {                    
                    alocaAluno(aluno, turno);
                    alunosAlocados.add(aluno);
                }
            }
        }

        return alunosAlocados;
    }

    private List<Aluno> alocaAlunosDistribuicaoEquitativa(List<Aluno> alunos, List<Turno> turnos) {
        int nAlunos = alunos.size();
        int nTurnos = turnos.size();
        int alunosPorTurno = nAlunos / nTurnos;

        List<Aluno> alunosAlocados = new ArrayList<>();

        for (Turno turno : turnos) {
            int alunosAlocadosAoTurno = 0;

            for (Aluno aluno : alunos) {
                if (alunosAlocados.contains(aluno)) {
                    continue;
                }
                if (alunosAlocadosAoTurno >= alunosPorTurno) {
                    break;
                }
                
                if (turno.turnoDisponivel() && aluno.espacoDisponivel(turno.getDiaDaSemana(), turno.getHora())) {
                    alocaAluno(aluno, turno);

                    alunosAlocadosAoTurno++;
                    alunosAlocados.add(aluno);
                }
            }
        }

        return alunosAlocados;
    }

    public void registaAlunos(List<String> codAlunos) {
        for (String codAluno : codAlunos) {
            this.alunoDAO.putAlunoUnidadeCurricular(codAluno, this.codUC);
        }
    }

    @Override
    public String toString() {
        return "---UnidadeCurricular---\n" + 
                "Código Unidade Curricular: " + codUC + "\n" +
                "Nome: " + nome + "\n" +
                "Curso: " + curso + "\n" +
                "Ano Curricular: " + anoCurricular + "\n" +
                "Ano de Curso: " + anoDeCurso + "\n" +
                politica.toString();
    }
}
