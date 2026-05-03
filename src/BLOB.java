import java.io.*;
import java.sql.*;

public class BLOB {

    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");
            //read from pc and write to db
            /*PreparedStatement statement= conn.prepareStatement("UPDATE `Employee` SET `resume`= ? WHERE `email`= ?");
            String email="omnia@gmail.com";

            //file input
            String home = System.getProperty("user.home");
            File resume= new File(home+"/IdeaProjects/JDBC/src/resume.pdf");
            FileInputStream res= new FileInputStream(resume);

            //set param
            statement.setBinaryStream(1,res);
            statement.setString(2,email);

            //execute
            System.out.println(statement.execute());*/

            PreparedStatement statement= conn.prepareStatement("SELECT `resume` FROM `Employee` WHERE `ID`=?");
            statement.setInt(1,1);

            ResultSet rs= statement.executeQuery();
            //set up a handle
            File resume= new File("resume_db.pdf");
            FileOutputStream output= new FileOutputStream(resume);

            //read BLOB from db and write to local file
            if(rs.next()){
                InputStream input= rs.getBinaryStream("resume");
                byte[] buffer =new byte[1024];
                while(input.read(buffer)>0){
                    output.write(buffer);
                }
            }

        } catch (SQLException | FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
