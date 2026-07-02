
package sweproject1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class SWEProject1 {

    public static void main(String[] args) {
         String url="jdbc:sqlserver://localhost:1433;databaseName=First";
         String user = "first";
         String pass ="123456";
        try {
           
            Connection con =DriverManager.getConnection(url, user, pass);
            System.out.println("Connection True");
        }
         catch(SQLException e){
            System.out.println("Connection Error");
            e.printStackTrace();
        }
        
      
    }
    
}
