package Employee_Database_App;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection {
	
	private final String URL ; 
	private final String driver  ;
	private final String uName ;
	private final String pWord ;
	
	public DB_Connection () {
		this.URL  = "jdbc:oracle:thin:@localhost:1527:orcl" ; 
		this.driver  = "oracle.jdbc.OracleDriver" ;
		this.uName = "rsp_3011" ; 
		this.pWord = "Rutvi" ; 
	}
	
	public Connection Connect () throws Exception {
	
	Class.forName (driver) ;
	
	Connection con = DriverManager.getConnection (URL, uName , pWord) ;
	return con ;
	
}

}