package Employee_Database_App;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class Entity implements Emp_Methods {
	
	private final Connection con ;
	private PreparedStatement pstmt ; 
	
	public Entity () throws Exception {
		DB_Connection db = new DB_Connection() ;
		this.con=db.Connect() ;
	}
	
	@Override
	public String addEmp(int empno, String ename, String job, long sal, int deptno) {
		
		String query = "INSERT INTO employee(empno, ename, job, sal, deptno) VALUES (?, ?, ?, ?, ?)" ;
		try {
		pstmt = con.prepareStatement(query) ;
		pstmt.setInt(1, empno);
		pstmt.setString(2, ename);
		pstmt.setString (3, job) ;
		pstmt.setLong(4, sal);
		pstmt.setInt(5, deptno);
		return (pstmt.executeUpdate() > 0) ? "Employee added successfully" : "Failed to add employee";
		}
		
		catch (Exception e ) {
			e.printStackTrace(); 
			return e.getMessage() ;
		}
		
	}

	@Override
	public void viewEmp() {
		String query = "select * from employee" ;
		try {
			pstmt = con.prepareStatement(query);
			ResultSet rs = pstmt.executeQuery() ;
			System.out.printf("%-10s %-20s %-10s %-10s %-10s\n", "ID" , "Name" , "Job" , "Salary" , "Dept No.");
			System.out.println("-----------------------------------------------------------------");
			while (rs.next()) {
				System.out.printf("%-10s %-20s %-10s %-10s %-10s\n" , rs.getInt(1) , rs.getString(2) , rs.getString(3) , rs.getLong(4), rs.getInt(5));
				
			}
			
		}
		catch(Exception e) {
			
		}
		
		
		
	}

	@Override
	public void viewEmpById(int empno) {
		String query = "select * from employee where id = ? " ;
		try {
			pstmt = con.prepareStatement(query);
			ResultSet rs = pstmt.executeQuery() ;
			System.out.printf("%-10s %-20s %-10s %-10s %-10s\n", "ID" , "Name" , "Job" , "Salary" , "Dept No.");
			System.out.println("-----------------------------------------------------------------");
			while (rs.next()) {
				System.out.printf("%-10s %-20s %-10s %-10s %-10s" , rs.getInt(1) , rs.getString(2) , rs.getString(3) , rs.getLong(4), rs.getInt(5));
				
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		
	}
	@Override
	public void  updateEmp(int empno ,String col, String data) {
		String query = "update employee set "+col+" = ? where empno = ?" ;
		try {
			pstmt = con.prepareStatement(query) ;
			pstmt.setString(1, data);
			pstmt.setInt(2, empno);
			System.out.println(pstmt.executeUpdate()>0 ? "Data Updated ! " : "No rows affected"); 
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		
	}

	@Override
	public void deleteEmp(int empno) {
		String query = "delete from employee where empno = ?" ;
		try {
			pstmt = con.prepareStatement(query) ;
			pstmt.setInt(1, empno);
			System.out.println(pstmt.executeUpdate()>0 ? "Data deleted ! " : "No rows affected"); 
		}
		catch (Exception e) {
			e.getMessage() ;
		}
		
	}
	
	

}
