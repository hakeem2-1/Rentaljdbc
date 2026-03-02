import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Getrental {

		public static void getrecords() throws Exception{
			String url = "jdbc:mysql://127.0.0.1:3306/rental";
			String username = "root";
			String password = "farookabd1";
			String query = "select * from records where SerialNo = 1";
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(query);
			while(rs.next()) {
				System.out.println("Serial Number is  : " + rs.getInt(1));
				System.out.println("Customer Name is : " + rs.getString(2));
				System.out.println("Phone Number : " + rs.getInt(3));
				System.out.println("vehicle name is " + rs.getString(4));
				System.out.println("vehicle number is" + rs.getString(5));
				System.out.println("renting period is " + rs.getInt(6));
				
				System.out.println("rental amount : " + rs.getInt(7));
				System.out.println("due : " + rs.getInt(8));
				System.out.println("rental date : " + rs.getDate(9));
				System.out.println("rental time : " + rs.getTime(10));
				
				System.out.println("status of vehicle  " + rs.getString(11));
			}		
			con.close();
		}
	public static void main(String[] args) throws Exception {
		getrecords();
	}
}

