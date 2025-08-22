package LN.SubSistemaAlunos;

import java.time.LocalTime;

public class Aluno {
    private String codAluno;
    private String nome;
    private String estatuto;
    private Horario horario;

    public Aluno(String codAluno, String nome, String estatuto, Horario horario) {
        this.codAluno = codAluno;
        this.nome = nome;
        this.estatuto = estatuto;
        this.horario = horario;
    }

    public String getCodAluno() {
        return codAluno;
    }

    public void setCodAluno(String codAluno) {
        this.codAluno = codAluno;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEstatuto() {
        return estatuto;
    }

    public void setEstatuto(String estatuto) {
        this.estatuto = estatuto;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    public void adicionaTurnoHorario(String codTurno) {
	    this.horario.adicionaTurno(codTurno);
    }

    public boolean espacoDisponivel(String diaDaSemana, LocalTime hora) {
        return this.horario.espacoDisponivel(diaDaSemana, hora);
    }

    @Override
    public String toString() {
        return "---Aluno---\n" + 
                "Código Aluno: " + codAluno + "\n" +
                "Nome: " + nome + "\n" +
                "Horário: " + horario + "\n";
    }
}
