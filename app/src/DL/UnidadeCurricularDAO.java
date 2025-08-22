package DL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import LN.SubSistemaUnidadesCurriculares.Politica;
import LN.SubSistemaUnidadesCurriculares.UnidadeCurricular;

public class UnidadeCurricularDAO implements Map<String, UnidadeCurricular> {
    public UnidadeCurricular put(String codUC, UnidadeCurricular unidadeCurricular) {
        UnidadeCurricular unidadeCurricularExistente = get(codUC);
        if (unidadeCurricularExistente == null) {
            if (unidadeCurricular.getPolitica().getCodPolitica() == null) {
                String politicaQuery = "INSERT INTO Politica (nome, descricao) VALUES (?, ?)";
                try (Connection conn = DAOConfig.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(politicaQuery, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.setString(1, unidadeCurricular.getPolitica().getNome());
                    stmt.setString(2, unidadeCurricular.getPolitica().getDescricao());
                    stmt.executeUpdate();
                    try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            unidadeCurricular.getPolitica().setCodPolitica(String.valueOf(generatedKeys.getInt(1)));
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            String query = "INSERT INTO UnidadeCurricular (codUC, nome, curso, anoCurricular, anoDeCurso, codPolitica) VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, codUC);
                stmt.setString(2, unidadeCurricular.getNome());
                stmt.setString(3, unidadeCurricular.getCurso());
                stmt.setInt(4, unidadeCurricular.getAnoCurricular());
                stmt.setString(5, unidadeCurricular.getAnoDeCurso());
                stmt.setInt(6, Integer.parseInt(unidadeCurricular.getPolitica().getCodPolitica()));
                stmt.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            String query = "UPDATE UnidadeCurricular SET nome = ?, curso = ?, anoCurricular = ?, anoDeCurso = ? WHERE codUC = ?";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, unidadeCurricular.getNome());
                stmt.setString(2, unidadeCurricular.getCurso());
                stmt.setInt(3, unidadeCurricular.getAnoCurricular());
                stmt.setString(4, unidadeCurricular.getAnoDeCurso());
                stmt.setString(5, codUC);
                stmt.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return unidadeCurricularExistente;
    }

    @Override
    public UnidadeCurricular remove(Object key) {
        return null;
    }

    @Override
    public void putAll(Map<? extends String, ? extends UnidadeCurricular> m) {

    }

    @Override
    public void clear() {

    }

    @Override
    public Set<String> keySet() {
        return Set.of();
    }

    public UnidadeCurricular get(String codUC) {
        String query = "SELECT uc.*, p.nome AS politicaNome, p.descricao AS politicaDescricao " +
                       "FROM UnidadeCurricular uc " +
                       "JOIN Politica p ON uc.codPolitica = p.codPolitica " +
                       "WHERE uc.codUC = ?";
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, codUC);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Politica politica = new Politica(
                        String.valueOf(rs.getInt("codPolitica")),
                        rs.getString("politicaNome"),
                        rs.getString("politicaDescricao")
                    );
                    return new UnidadeCurricular(
                        rs.getString("codUC"),
                        rs.getString("nome"),
                        rs.getString("curso"),
                        rs.getInt("anoCurricular"),
                        rs.getString("anoDeCurso"),
                        politica
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public UnidadeCurricular remove(String codUC) {
        UnidadeCurricular unidadeCurricular = get(codUC);
        if (unidadeCurricular != null) {
            String query = "DELETE FROM UnidadeCurricular WHERE codigo = ?";
            try (Connection conn = DAOConfig.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, codUC);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return unidadeCurricular;
    }

    public boolean containsKey(String codUC) {
        return get(codUC) != null;
    }

    public int size() {
        String query = "SELECT COUNT(*) AS total FROM UnidadeCurricular";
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
    public UnidadeCurricular get(Object key) {
        return null;
    }

    public List<UnidadeCurricular> values() {
        String query = "SELECT uc.*, p.nome AS politicaNome, p.descricao AS politicaDescricao " +
                       "FROM UnidadeCurricular uc " +
                       "JOIN Politica p ON uc.codPolitica = p.codPolitica";
        List<UnidadeCurricular> unidadesCurriculares = new ArrayList<>();
        try (Connection conn = DAOConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Politica politica = new Politica(
                    String.valueOf(rs.getInt("codPolitica")),
                    rs.getString("politicaNome"),
                    rs.getString("politicaDescricao")
                );
                unidadesCurriculares.add(new UnidadeCurricular(
                    rs.getString("codUC"),
                    rs.getString("nome"),
                    rs.getString("curso"),
                    rs.getInt("anoCurricular"),
                    rs.getString("anoDeCurso"),
                    politica
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return unidadesCurriculares;
    }

    @Override
    public Set<Entry<String, UnidadeCurricular>> entrySet() {
        return Set.of();
    }
}
