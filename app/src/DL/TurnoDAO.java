package DL;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import LN.SubSistemaUnidadesCurriculares.Politica;
import LN.SubSistemaUnidadesCurriculares.Sala;
import LN.SubSistemaUnidadesCurriculares.Turno;
import LN.SubSistemaUnidadesCurriculares.UnidadeCurricular;

public class TurnoDAO implements Map<String, Turno> {
    public Turno put(String codTurno, Turno turno) {
        Turno turnoExistente = get(codTurno);
        if (turnoExistente == null) {
            String query = "INSERT INTO Turno (codTurno, diaDaSemana, hora, vagas, nome, tipo, codSala, codUnidadeCurricular) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setInt(1, Integer.parseInt(codTurno));
                stmt.setString(2, turno.getDiaDaSemana());
                stmt.setString(3, turno.getHora().toString());
                stmt.setInt(4, turno.getVagas());
                stmt.setString(5, turno.getNome());
                stmt.setString(6, turno.getTipo());
                stmt.setInt(7, Integer.parseInt(turno.getSala().getCodSala()));
                stmt.setString(8, turno.getUnidadeCurricular().getCodUC());

                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            String query = "UPDATE Turno SET diaDaSemana = ?, hora = ?, vagas = ?, nome = ?, tipo = ?, codSala = ?, codUnidadeCurricular = ? WHERE codTurno = ?";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, turno.getDiaDaSemana());
                stmt.setString(2, turno.getHora().toString());
                stmt.setInt(3, turno.getVagas());
                stmt.setString(4, turno.getNome());
                stmt.setString(5, turno.getTipo());
                stmt.setInt(6, Integer.parseInt(turno.getSala().getCodSala()));
                stmt.setString(7, turno.getUnidadeCurricular().getCodUC());
                stmt.setInt(8, Integer.parseInt(codTurno));

                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return turno;
    }

    @Override
    public Turno remove(Object key) {
        return null;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Turno> m) {

    }

    @Override
    public void clear() {

    }

    @Override
    public Set<String> keySet() {
        return Set.of();
    }

    public Turno get(String codTurno) {
        String query = "SELECT t.*, s.nome AS salaNome, s.capacidade, uc.nome AS ucNome, uc.curso, uc.anoCurricular, uc.anoDeCurso, p.codPolitica, p.nome AS politicaNome, p.descricao " +
                       "FROM Turno t " +
                       "JOIN Sala s ON t.codSala = s.codSala " +
                       "JOIN UnidadeCurricular uc ON t.codUnidadeCurricular = uc.codUC " +
                       "JOIN Politica p ON uc.codPolitica = p.codPolitica " +
                       "WHERE t.codTurno = ?";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, Integer.parseInt(codTurno));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Sala sala = new Sala(
                        String.valueOf(rs.getInt("codSala")),
                        rs.getString("salaNome"),
                        rs.getInt("capacidade")
                    );
                    Politica politica = new Politica(
                        String.valueOf(rs.getInt("codPolitica")),
                        rs.getString("politicaNome"),
                        rs.getString("descricao")
                    );
                    UnidadeCurricular unidadeCurricular = new UnidadeCurricular(
                        rs.getString("codUnidadeCurricular"),
                        rs.getString("ucNome"),
                        rs.getString("curso"),
                        rs.getInt("anoCurricular"),
                        rs.getString("anoDeCurso"),
                        politica
                    );
                    return new Turno(
                        String.valueOf(rs.getInt("codTurno")),
                        rs.getString("diaDaSemana"),
                        LocalTime.parse(rs.getString("hora")),
                        rs.getInt("vagas"),
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        sala,
                        unidadeCurricular
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Turno remove(String codTurno) {
        Turno turno = get(codTurno);
        if (turno != null) {
            String query = "DELETE FROM Turno WHERE codTurno = ?";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setInt(1, Integer.parseInt(codTurno));
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return turno;
    }

    public boolean containsKey(String codTurno) {
        return get(codTurno) != null;
    }

    public int size() {
        String query = "SELECT COUNT(*) AS total FROM Turno";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public boolean containsKey(Object key) {
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        return false;
    }

    @Override
    public Turno get(Object key) {
        return null;
    }

    public List<Turno> values() {
        String query = "SELECT t.*, s.nome AS salaNome, s.capacidade, uc.nome AS ucNome, uc.curso, uc.anoCurricular, uc.anoDeCurso, p.codPolitica, p.nome AS politicaNome, p.descricao " +
                       "FROM Turno t " +
                       "JOIN Sala s ON t.codSala = s.codSala " +
                       "JOIN UnidadeCurricular uc ON t.codUnidadeCurricular = uc.codUC " +
                       "JOIN Politica p ON uc.codPolitica = p.codPolitica";
        List<Turno> turnos = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Sala sala = new Sala(
                    String.valueOf(rs.getInt("codSala")),
                    rs.getString("salaNome"),
                    rs.getInt("capacidade")
                );
                Politica politica = new Politica(
                    String.valueOf(rs.getInt("codPolitica")),
                    rs.getString("politicaNome"),
                    rs.getString("descricao")
                );
                UnidadeCurricular unidadeCurricular = new UnidadeCurricular(
                    rs.getString("codUnidadeCurricular"),
                    rs.getString("ucNome"),
                    rs.getString("curso"),
                    rs.getInt("anoCurricular"),
                    rs.getString("anoDeCurso"),
                    politica
                );
                turnos.add(new Turno(
                    String.valueOf(rs.getInt("codTurno")),
                    rs.getString("diaDaSemana"),
                    LocalTime.parse(rs.getString("hora")),
                    rs.getInt("vagas"),
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    sala,
                    unidadeCurricular
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return turnos;
    }

    @Override
    public Set<Entry<String, Turno>> entrySet() {
        return Set.of();
    }

    public void putHorarioTurno(String codHorario, String codTurno) {
        String query = "INSERT INTO HorarioTurno (codHorario, codTurno) VALUES (?, ?)" +
                       "ON DUPLICATE KEY UPDATE codHorario = ?, codTurno = ?";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, Integer.parseInt(codHorario));
            stmt.setInt(2, Integer.parseInt(codTurno));
            stmt.setInt(3, Integer.parseInt(codHorario));
            stmt.setInt(4, Integer.parseInt(codTurno));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Turno> getTurnosPorUC(String codUC) {
        String query = "SELECT t.*, s.nome AS salaNome, s.capacidade, uc.nome AS ucNome, uc.curso, uc.anoCurricular, uc.anoDeCurso, p.codPolitica, p.nome AS politicaNome, p.descricao " +
                       "FROM Turno t " +
                       "JOIN Sala s ON t.codSala = s.codSala " +
                       "JOIN UnidadeCurricular uc ON t.codUnidadeCurricular = uc.codUC " +
                       "JOIN Politica p ON uc.codPolitica = p.codPolitica " +
                       "WHERE t.codUnidadeCurricular = ?";
        List<Turno> turnos = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, codUC);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Sala sala = new Sala(
                        String.valueOf(rs.getInt("codSala")),
                        rs.getString("salaNome"),
                        rs.getInt("capacidade")
                    );
                    Politica politica = new Politica(
                        String.valueOf(rs.getInt("codPolitica")),
                        rs.getString("politicaNome"),
                        rs.getString("descricao")
                    );
                    UnidadeCurricular unidadeCurricular = new UnidadeCurricular(
                        rs.getString("codUnidadeCurricular"),
                        rs.getString("ucNome"),
                        rs.getString("curso"),
                        rs.getInt("anoCurricular"),
                        rs.getString("anoDeCurso"),
                        politica
                    );
                    turnos.add(new Turno(
                        String.valueOf(rs.getInt("codTurno")),
                        rs.getString("diaDaSemana"),
                        LocalTime.parse(rs.getString("hora")),
                        rs.getInt("vagas"),
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        sala,
                        unidadeCurricular
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return turnos;
    }

    public List<Turno> getTurnosPorHorario(String codHorario) {
        String query = "SELECT t.*, s.nome AS salaNome, s.capacidade, uc.nome AS ucNome, uc.curso, uc.anoCurricular, uc.anoDeCurso, p.codPolitica, p.nome AS politicaNome, p.descricao " +
                       "FROM Turno t " +
                       "JOIN Sala s ON t.codSala = s.codSala " +
                       "JOIN UnidadeCurricular uc ON t.codUnidadeCurricular = uc.codUC " +
                       "JOIN Politica p ON uc.codPolitica = p.codPolitica " +
                       "JOIN HorarioTurno ht ON t.codTurno = ht.codTurno " +
                       "WHERE ht.codHorario = ?";
        List<Turno> turnos = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, Integer.parseInt(codHorario));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Sala sala = new Sala(
                        String.valueOf(rs.getInt("codSala")),
                        rs.getString("salaNome"),
                        rs.getInt("capacidade")
                    );
                    Politica politica = new Politica(
                        String.valueOf(rs.getInt("codPolitica")),
                        rs.getString("politicaNome"),
                        rs.getString("descricao")
                    );
                    UnidadeCurricular unidadeCurricular = new UnidadeCurricular(
                        rs.getString("codUnidadeCurricular"),
                        rs.getString("ucNome"),
                        rs.getString("curso"),
                        rs.getInt("anoCurricular"),
                        rs.getString("anoDeCurso"),
                        politica
                    );
                    turnos.add(new Turno(
                        String.valueOf(rs.getInt("codTurno")),
                        rs.getString("diaDaSemana"),
                        LocalTime.parse(rs.getString("hora")),
                        rs.getInt("vagas"),
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        sala,
                        unidadeCurricular
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return turnos;
    }
}
