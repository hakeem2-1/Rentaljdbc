import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Batchs {
	public static void vehs() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/rental";
		String username = "root";
		String password = "farookabd1";
		String query = "insert into veh values ( ? , ? , ? )";
		Connection con = DriverManager.getConnection(url, username, password);
		con.setAutoCommit(false);
		PreparedStatement ps = con.prepareStatement(query);
	    ps.setString(1, "lamborghini hurricane '07");
	    ps.setString(2, "TN09HD0020");
	    ps.setString(3, "available to rent");
	    ps.addBatch();
	    ps.setString(1, "lamborghini '04");
	    ps.setString(2, "TN09HD8920");
	    ps.setString(3, "available to rent");
	    ps.addBatch();
	    ps.setString(1, "lamborghini hurricane '21");
	    ps.setString(2, "TN01JD6720");
	    ps.setString(3, "available to rent");
	    ps.addBatch();
	    
	   
	   ps.executeBatch();
	    con.commit();
	    System.out.println("success");
	    con.close();
	}
public static void main(String[] args) throws Exception {
	vehs();
}
}
