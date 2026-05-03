import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

public class batchInert {

    public static void main(String[] args) throws SQLException {

        String insert="INSERT INTO `Employee`( `name`, `email`, `salary`) VALUES (?,?,?)";
        try(
                //1.get connection
                Connection conn= DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");
                //2.prepare statements
                PreparedStatement ps= conn.prepareStatement(insert);
                ){
            //3.set autoCommit to false
            conn.setAutoCommit(false);

            //4.set parameters
            // first batch
            ps.setString(1,"Ahmed");
            ps.setString(2,"ahmed@gmail.com");
            ps.setInt(3,5000);
            ps.addBatch();

            // second batch
            ps.setString(1,"Malek");
            ps.setString(2,"malek@gmail.com");
            ps.setInt(3,6000);
            ps.addBatch();

            // third batch
            ps.setString(1,"Menna");
            ps.setString(2,"menna@gmail.com");
            ps.setInt(3,9000);
            ps.addBatch();

            //5.execute batch
            System.out.println(Arrays.toString(ps.executeBatch()));

            /*try{
                conn.commit();
            }catch (SQLException e){
                e.printStackTrace();
                conn.rollback();
            }*/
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
