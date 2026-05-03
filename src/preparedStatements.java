import java.sql.*;
import java.util.Scanner;

public class preparedStatements {

    public static void main(String[] args) {

        String name;
        String email;
        int salary;

        Scanner s= new Scanner(System.in);
        int id=s.nextInt();
        name=s.next();
        email=s.next();
        salary=s.nextInt();
        try {
            //1.get a connection to database
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");

            //2.write query with placeholders (?)
            String update="UPDATE `Employee` SET `name`=?,`email`=?,`salary`=? WHERE `ID`=?";
            String select="SELECT * FROM `Employee` WHERE `ID` = ?";
            //3.create statement-> prepared Statement

            /*input-> admin' OR '1'='1 changes the query syntax making it true so it retrieves all rows
            String insertex="SELECT * FROM `Employee` WHERE `name` = '" + name + "';";
            ResultSet resultSet= statement.executeQuery(insertex);*/

            /*Why this is safe: the ? placeholder separates SQL structure from data.
            When you call ps.setString(1, username), the JDBC driver sends the parameter as a value,
            not as SQL text, so admin' OR '1'='1 becomes the literal username value — it cannot inject SQL syntax.*/

            PreparedStatement myStmt=conn.prepareStatement(select);
            PreparedStatement myStmt2=conn.prepareStatement(update);
            //4.set parameters values, 1-indexed
            myStmt2.setString(1,name);
            myStmt2.setString(2,email);
            myStmt2.setInt(3,salary);
            myStmt2.setInt(4,id);
            myStmt.setInt(1,id);
            //process resultset
            ResultSet resultSet= myStmt.executeQuery();
            int row=myStmt2.executeUpdate();
            System.out.println("rows updated: "+row);
            while(resultSet.next()){
                System.out.println(resultSet.getString("ID")+", "+resultSet.getString("name")+", "+
                        resultSet.getString("email")+", "+resultSet.getString("salary"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }

    }
}
