import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class transactions {

    public static void main(String[] args) throws SQLException {
        //1.get connection
        String insert="INSERT INTO `Employee`( `name`, `email`, `salary`) VALUES (?,?,?)";
        String update="UPDATE `Employee` SET `salary`=? WHERE `email`=?";
        try (Connection conn =
                     DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");
             //2.prepare statements
             PreparedStatement ps = conn.prepareStatement(insert);
             PreparedStatement ps1=conn.prepareStatement(update);
        ) {
            //3.set autoCommit to false
            conn.setAutoCommit(false);
            //4.set parameters
            ps.setString(1,"Yasmeen");
            ps.setString(2,"Yasmeen@gmail.com");
            ps.setInt(3,9000);
            //5.execute
            System.out.println("rows affected: "+ps.executeUpdate());

            ps1.setInt(1,10000);
            ps1.setString(2,"mary@gmail.com");

            System.out.println("rows affected: "+ps1.executeUpdate());

            Scanner s= new Scanner(System.in);
            System.out.println("want to proceed? (y/n)");
            String userConfirm= s.next();
            if(userConfirm.toLowerCase().equals("y")||userConfirm.toLowerCase().equals("yes")){
                //6.commit
                conn.commit();
                System.out.println("changes added successfully");
            }else{
                //6.if failed then rollback
                conn.rollback();
                System.out.println("Task failed");
            }
        }
    }
}

