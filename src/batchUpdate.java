import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

public class batchUpdate {
    public static void main(String[] args) throws SQLException {
        String update="UPDATE `Employee` SET `salary`=? WHERE `ID`=?";
        try(
                //1.get connection
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");
                //2.prepare statements
                PreparedStatement ps = conn.prepareStatement(update);
                ){
                //3.set autoCommit to false
            conn.setAutoCommit(false);

            //4.set parameters
            ps.setInt(1,10111);
            ps.setInt(2,2);
            ps.addBatch();
            ps.setInt(1,11110);
            ps.setInt(2,6);
            ps.addBatch();

            //5.execute
            System.out.println(Arrays.toString(ps.executeBatch()));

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
