package LN.SubSistemaAlunos;

import java.time.LocalTime;
import java.util.List;

import DL.TurnoDAO;
import LN.SubSistemaUnidadesCurriculares.Turno;

public class Horario {
    private String codHorario;
    private TurnoDAO turnoDAO = new TurnoDAO();

    public Horario() {
        this.codHorario = null;
    }

    public Horario(String codHorario) {
        this.codHorario = codHorario;
    }

    public String getCodHorario() {
        return codHorario;
    }

    public void setCodHorario(String codHorario) {
        this.codHorario = codHorario;
    }

    public void adicionaTurno(String codTurno) {
        this.turnoDAO.putHorarioTurno(this.codHorario, codTurno);
    }
  
    public List<Turno> getTurnos() {
        return turnoDAO.getTurnosPorHorario(codHorario);
    }

    public boolean espacoDisponivel(String diaDaSemana, LocalTime hora) {
        for (Turno t : getTurnos()) {
            if (t.getDiaDaSemana().equals(diaDaSemana) && t.getHora().equals(hora)) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        String print = "---Horario---\n" +
                        "Código Horario: " + codHorario + "\n";
                        
        for (Turno t : getTurnos()) {
            print += t.toString();
            print += "\n";
        }

        return print;
    }
}
