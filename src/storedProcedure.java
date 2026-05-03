import java.sql.*;

public class storedProcedure {

    public static void main(String[] args) {

        Connection conn = null;
        try {
            //1.get a connection to database
            conn = DriverManager.getConnection("jdbc:mysql://localhost/JDBCdemo", "root", "password");

            //2.call function/storedProcedure "{call procedureName(?,?)}" --> ? for parameters
            //CallableStatement cs= conn.prepareCall("{call increase_salary(?,?)}");
            //increase_salary(IN id INT,IN amount DECIMAL(10,2))

            CallableStatement cs2= conn.prepareCall("{call set_name(?,?)}");
            //set_name(IN id INT,INOUT namee VARCHAR(65))

            //CallableStatement cs1= conn.prepareCall("{call greet(?,?)}");
            //greet(IN name VARCHAR(65), OUT msg VARCHAR(100))


            //3.set parameters mystmt.setDouble/String(order: 1-indexed, value) for IN param
            /*cs.setInt(1,2);
            cs.setInt(2,200);*/

            //for every OUT param use registerOUTParam(order, Types.VARCHAR/INT...)
            /*cs1.registerOutParameter(2,Types.VARCHAR);
            cs1.setString(1,"Amal");*/

            //for every INOUT param use both setString/Double.. AND registerOutParam
            cs2.setInt(1,1);
            cs2.setString(2,"Rytal");

            //4.execute
            //cs.execute();
            /*cs1.execute();
            System.out.println(cs1.getString(2));*/
            cs2.execute();
            //System.out.println();


            ResultSet resultSet=conn.prepareCall("{call selectAll}").executeQuery();
            while (resultSet.next()){
                System.out.println(resultSet.getString("ID")+", "+resultSet.getString("name")+", "+
                        resultSet.getString("email")+", "+resultSet.getString("salary"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    }
