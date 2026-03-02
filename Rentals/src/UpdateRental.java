import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateRental {
	public static void update() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/rental";
		String username = "root";
		String password = "farookabd1";
		String query = "update records set RentalAmount = 1250  where SerialNo = 2 ";
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement ps = con.prepareStatement(query);

		ps.executeUpdate();
		con.close();
	}
public static void main(String[] args) throws Exception {
	update();
}
}
