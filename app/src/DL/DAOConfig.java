package DL;

import java.sql.*;

public class DAOConfig {

    private static final String URL = "jdbc:mysql://localhost:3306/geshorarios?useSSL=true";
    private static final String USER = "root"; 
    private static final String PASSWORD = "root";
    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }

    public static void closeResources(PreparedStatement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
