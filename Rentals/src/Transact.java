import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Transact {
	public static void groots(){
		String url = "jdbc:mysql://127.0.0.1:3306/rental";
		String username = "root";
		String password = "farookabd1";
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			con.setAutoCommit(false);
			Statement st = con.createStatement();
//			st.executeUpdate("insert into records values(4 ,  'Mr Baklawa' ,	1234567790	,'Honda Civic 08',	'TN01SE8004',	2,	3500,	0,	'2025-01-21',	'02:21:20',	'returned' )");
			st.executeUpdate("update records set RentalStatus = 'returned' where SerialNo = 1");
//			st.execute("delete from records where SerialNo = 4");

			con.commit();
			System.out.println("Transcation success");
}catch(Exception e ){
	e.printStackTrace();
}
	}
public static void main(String[] args) {
	groots();
}
}


