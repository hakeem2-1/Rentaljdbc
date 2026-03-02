import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;

public class Meta {
	public static void cfood() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/rental";
		String username = "root";
		String password = "farookabd1";
		String query = "select * from veh";
		Connection con = DriverManager.getConnection(url, username, password);
		DatabaseMetaData dt = con.getMetaData();
		System.out.println("column names : " + dt.tabl);
		
		
	}
public static void main(String[] args) throws Exception {
	cfood();
}
}

