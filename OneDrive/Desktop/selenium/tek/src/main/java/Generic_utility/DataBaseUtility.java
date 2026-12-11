//package Generic_utility;
//
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//
//public class DataBaseUtility {
//Connection con;
//public void connectToDatabase() {
//	Driver driver=new Driver();
//	DriverManager.registerDriver(driver);
//	con=DriverManager.getConnection("url,usn,pwd");
//}
//public ResultSet getDatafromDatabase(String query) {
//	Stat=con.createStatement();
//	ResultSet result=Stat.executeQuery(query);
//	return result;
//	
//}
//}
//
//
//

package Generic_utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataBaseUtility {

    Connection con;
    Statement stat;

    // Connect to Database
    public void connectToDatabase() throws Exception {

        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/demo",
            "root",
            "root"
        );

        System.out.println("Database Connected Successfully");
    }

    // Execute Query and Return ResultSet
    public ResultSet getDatafromDatabase(String query)
            throws Exception {

        stat = con.createStatement();

        ResultSet result = stat.executeQuery(query);

        return result;
    }

    // Close Database Connection
    public void closeDatabase() throws Exception {

        if (con != null) {
            con.close();
            System.out.println("Database Connection Closed");
        }
    }
}
