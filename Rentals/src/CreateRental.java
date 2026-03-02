import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Time;

public class CreateRental {
	public static void create() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/rental";
		String username = "root";
		String password = "farookabd1";
		String query = "insert into records values ( ? , ? , ? , ? , ?, ? , ? , ? , ? , ?,? )";
		String quer = "insert into veh values (? , ? , ?  )";
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement ps = con.prepareStatement(query);
		PreparedStatement vh = con.prepareStatement(quer);
		ps.setInt(1, 4);
		ps.setString(2, " Mrs fugazi");
		ps.setInt(3, 1247676320);
		ps.setString(4, "Lamborgini hurrucane '09");
		ps.setString(5, "TN63DO0001");
		ps.setInt(6, 3);
		ps.setInt(7, 30000);
		ps.setInt(8, 0);
		ps.setDate(9,Date.valueOf("2025-03-03"));
		ps.setTime(10,Time.valueOf("10:14:09"));
		ps.setString(11, "rented out");
		ps.executeUpdate();
	
		vh.setString(1, "Renault Kwid'21");
		vh.setString(2, "TN03DF3421");
		vh.setString(3, "available to rent ");
		vh.executeUpdate();
		con.close();
	}
public static void main(String[] args) throws Exception {
	create();
}
}
