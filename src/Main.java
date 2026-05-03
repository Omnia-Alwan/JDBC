import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {


        String name;
        String email;
        int salary;

        Scanner s= new Scanner(System.in);
          name=s.nextLine();
      //  email=s.next();
        //int id=s.nextInt();
        //salary=s.nextInt();
        Connection conn= null;
        try {
            //1.get a connection to database
            conn = DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo","root","password");

            //2.create a statement
            Statement statement= conn.createStatement();


            //3.execute sql query
            //INSERT query
            /*String insert="INSERT INTO `Employee`( `name`, `email`, `salary`) VALUES ('"+name+"','"+email+"','"+salary+"')";
            int rs= statement.executeUpdate(insert);*/

            //UPDATE query
            /*String update="UPDATE `Employee` SET `salary`='"+salary+"' WHERE `ID` ='"+id+"'";
            int rs =statement.executeUpdate(update);*/

            //DELETE query
            /*String delete="delete from `Employee` where `ID`='"+id+"'";
            boolean rs=statement.execute(delete);*/

            //display all query
            String display="SELECT * FROM `Employee`";


            String insertex="SELECT * FROM `Employee` WHERE `name` = '" + name + "';";
            ResultSet resultSet= statement.executeQuery(insertex);


            //4.process the result set
            //System.out.println("rows affected: "+rs);
            while(resultSet.next()){
                System.out.println(resultSet.getString("ID")+", "+resultSet.getString("name")+", "+
                        resultSet.getString("email")+", "+resultSet.getString("salary"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}