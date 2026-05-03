import java.sql.*;

public class ResultSetMeta {

    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");

            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM `Employee`");
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            for (int col = 1; col <= columnCount; col++) {
                System.out.println("Column name: " + rsmd.getColumnName(col));
                System.out.println("Column type name: " + rsmd.getColumnTypeName(col));
                System.out.println("Is nullable: " + rsmd.isNullable(col));
                System.out.println("Is autoIncrement: " + rsmd.isAutoIncrement(col));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
