package LN.SubSistemaUnidadesCurriculares;

import java.time.LocalTime;
import java.util.List;

import DL.AlunoDAO;
import LN.SubSistemaAlunos.Aluno;

public class Turno {
    private String codTurno;
    private String diaDaSemana;
    private LocalTime hora;
    private int vagas;
    private String nome;
    private String tipo;
    private Sala sala;
    private UnidadeCurricular unidadeCurricular;
    private AlunoDAO alunoDAO = new AlunoDAO();

    public Turno() {
    }

    public Turno(String codTurno, String diaDaSemana, LocalTime hora, int vagas, String nome, String tipo, Sala sala, UnidadeCurricular unidadeCurricular) {
        this.codTurno = codTurno;
        this.diaDaSemana = diaDaSemana;
        this.hora = hora;
        this.vagas = vagas;
        this.nome = nome;
        this.tipo = tipo;
        this.sala = sala;
        this.unidadeCurricular = unidadeCurricular;
    }

    public String getCodTurno() {
        return codTurno;
    }

    public void setCodTurno(String codTurno) {
        this.codTurno = codTurno;
    }

    public String getDiaDaSemana() {
        return diaDaSemana;
    }

    public void setDiaDaSemana(String diaDaSemana) {
        this.diaDaSemana = diaDaSemana;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        this.vagas = vagas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public UnidadeCurricular getUnidadeCurricular() {
        return unidadeCurricular;
    }

    public void setUnidadeCurricular(UnidadeCurricular unidadeCurricular) {
        this.unidadeCurricular = unidadeCurricular;
    }

    public void alocarAluno(String codAluno) {
	    this.alunoDAO.putAlunoTurno(codAluno, this.codTurno);
	    this.vagas--;
    }
  
    public boolean turnoDisponivel() {
        return (this.vagas > 0);
    }

    public List<Aluno> getAlunos() {
        return this.alunoDAO.getAlunosPorTurno(this.codTurno);
    }

    @Override
    public String toString() {
        return "---Turno---\n" + 
                "Código Turno: " + codTurno + "\n" + 
                "Dia da Semana: " + diaDaSemana + "\n" + 
                "Hora: " + hora + "\n" + 
                "Vagas: " + vagas + "\n" + 
                "Nome: " + nome + "\n" + 
                "Tipo: " + tipo + "\n" + 
                sala.toString() + 
                unidadeCurricular.toString();
    }
}
