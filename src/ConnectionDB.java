import java.sql.*;

public class ConnectionDB {
	Connection con;
	PreparedStatement pst;
	ResultSet rs;

	public Connection Connect() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost/carforrent", "root", "");
		} catch (ClassNotFoundException ex) {
			ex.printStackTrace();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}

		return con;
	}
}
