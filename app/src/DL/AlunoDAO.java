package DL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import LN.SubSistemaAlunos.Aluno;
import LN.SubSistemaAlunos.Horario;

public class AlunoDAO implements Map<String, Aluno> {
    public Aluno put(String codAluno, Aluno aluno) {
        Aluno alunoExistente = get(codAluno);
        if (alunoExistente == null) {
            if (aluno.getHorario().getCodHorario() == null) {
                String horarioQuery = "INSERT INTO Horario () VALUES ()";
                try (Connection conn = DAOConfig.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(horarioQuery, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.executeUpdate();
                    try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            aluno.getHorario().setCodHorario(String.valueOf(generatedKeys.getInt(1)));
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            String query = "INSERT INTO Aluno (codAluno, nome, estatuto, codHorario) VALUES (?, ?, ?, ?)";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, codAluno);
                stmt.setString(2, aluno.getNome());
                stmt.setString(3, aluno.getEstatuto());
                stmt.setInt(4, Integer.parseInt(aluno.getHorario().getCodHorario()));
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            String query = "UPDATE Aluno SET nome = ?, estatuto = ? WHERE codAluno = ?";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, aluno.getNome());
                stmt.setString(2, aluno.getEstatuto());
                stmt.setString(3, codAluno);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return alunoExistente;
    }

    @Override
    public Aluno remove(Object key) {
        return null;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Aluno> m) {

    }

    @Override
    public void clear() {

    }

    @Override
    public Set<String> keySet() {
        return Set.of();
    }

    public Aluno get(String codAluno) {
        String query = "SELECT * FROM Aluno WHERE codAluno = ?";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, codAluno);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Horario horario = new Horario(String.valueOf(rs.getInt("codHorario")));
                    return new Aluno(rs.getString("codAluno"), rs.getString("nome"), rs.getString("estatuto"), horario);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Aluno remove(String codAluno) {
        Aluno aluno = get(codAluno);
        if (aluno != null) {
            String query = "DELETE FROM Aluno WHERE codAluno = ?";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, codAluno);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return aluno;
    }

    public boolean containsKey(String codAluno) {
        return get(codAluno) != null;
    }

    public int size() {
        String query = "SELECT COUNT(*) AS total FROM Aluno";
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
    public Aluno get(Object key) {
        return null;
    }

    public List<Aluno> values() {
        String query = "SELECT * FROM Aluno";
        List<Aluno> alunos = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Horario horario = new Horario(String.valueOf(rs.getInt("codHorario")));
                alunos.add(new Aluno(rs.getString("codAluno"), rs.getString("nome"), rs.getString("estatuto"), horario));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    @Override
    public Set<Entry<String, Aluno>> entrySet() {
        return Set.of();
    }

    public void putAlunoTurno(String codAluno, String codTurno) {
        String query = "INSERT INTO AlunoTurno (codAluno, codTurno) VALUES (?, ?)" +
                       "ON DUPLICATE KEY UPDATE codAluno = ?, codTurno = ?";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
    
            stmt.setString(1, codAluno);
            stmt.setInt(2, Integer.parseInt(codTurno));
            stmt.setString(3, codAluno);
            stmt.setInt(4, Integer.parseInt(codTurno));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Aluno> getAlunosPorUC(String codUC) {
        String query = "SELECT a.* FROM Aluno a " +
                       "JOIN AlunoUnidadeCurricular auc ON a.codAluno = auc.codAluno " +
                       "WHERE auc.codUC = ?";
        List<Aluno> alunos = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, codUC);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Horario horario = new Horario(String.valueOf(rs.getInt("codHorario")));
                    alunos.add(new Aluno(rs.getString("codAluno"), rs.getString("nome"), rs.getString("estatuto"), horario));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    public List<Aluno> getAlunosPorTurno(String codTurno) {
        String query = "SELECT a.* FROM Aluno a " +
                       "JOIN AlunoTurno at ON a.codAluno = at.codAluno " +
                       "WHERE at.codTurno = ?";
        List<Aluno> alunos = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, Integer.parseInt(codTurno));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Horario horario = new Horario(String.valueOf(rs.getInt("codHorario")));
                    alunos.add(new Aluno(rs.getString("codAluno"), rs.getString("nome"), rs.getString("estatuto"), horario));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    public void putAlunoUnidadeCurricular(String codAluno, String codUC) {
        String query = "INSERT INTO AlunoUnidadeCurricular (codAluno, codUC) VALUES (?, ?)" +
                       "ON DUPLICATE KEY UPDATE codAluno = ?, codUC = ?";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, codAluno);
            stmt.setString(2, codUC);
            stmt.setString(3, codAluno);
            stmt.setString(4, codUC);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
