package Employee_Database_App;
import java.util.Scanner ;
public class ConsoleUI {
	  static Scanner scn ;
	public static void ui  () throws Exception {
		Entity e = new Entity() ;
		
		 scn = new Scanner (System.in) ;
		while (true) {
		
		System.out.print("""
				
					------------------------------------------------------------------------------------------------------
										Employee Management System
					------------------------------------------------------------------------------------------------------
					Please Choose an option :
					
					1.  Add a New Employee data
					2.  Get all Data
					3.  Get employee by id 
					4.  Update employee data 
					5.  Delete data
					6.  Exit
					
					Enter your Choice :  """);
		String choice = scn.next() ;
		
		if (choice.matches("^[1-6]$")) { 
		
		switch (choice) {
		case "1" -> { 
			
			System.out.print("Enter Employee id : ");
			int id = scn.nextInt() ;
			scn.nextLine() ;
			System.out.print("Enter Employee name : ");
			String ename = scn.nextLine() ;
			System.out.print("Enter Employee job : ");
			String job = scn.nextLine() ;
			System.out.print("Enter Employee Salary : ");
			long sal= scn.nextLong() ;
			System.out.print("Enter Department no : ");
			int deptno = scn.nextInt() ;
			System.out.println(e.addEmp(id, ename, job, sal, deptno));
			 System.out.println(); 
		
		
		}
		case "2" -> {e.viewEmp(); System.out.println();}
		case "3" -> {
			System.out.print("Enter employee id : ");
			e.viewEmpById(scn.nextInt());; System.out.println();}
		case "4" -> {
			System.out.print("Enter employee id : ");
			int id = scn.nextInt() ;
			while (true) {
			System.out.print("""
					What to update ? 
					1. Name 
					2. Job
					3. Salary
					4. Dept number
					5. Exit
					
					Enter your choice : """); 
			String choice1 = scn.next();
			String col = "" ;
			if (choice1.matches("^[1-6]$")) {
				switch (choice1) {
				case "1" -> {col = col + "ename" ; e.updateEmp(id, col, printMsg("Name")); }
				case "2" -> {col = col + "job" ; e.updateEmp(id, col, printMsg("Job"));}
				case "3" -> {col = col + "sal" ; e.updateEmp(id, col, printMsg("Salary"));}
				case "4" -> {col = col + "deptno" ; e.updateEmp(id, col, printMsg("Dept No"));}
				
				case "5" -> {break;}
				
				}break ;
			}
			
			else {
				System.out.println("Invalid Input ! ");
			}
		
			
			}
			
			}
		case "5" -> {System.out.print("Enter employee ID : "); e.deleteEmp(scn.nextInt());}
		case "6" ->{System.out.println("Thank you ! "); System.exit(0);}
	
		} }
		
		else {
			System.out.println("Enter valid input ! ");
			System.out.println();
		}				
		
		
	} }
	
	
	private static String printMsg(String para) {
		System.out.print("Enter "+para+" to update : ");
		scn = new Scanner (System.in) ;
		String data = scn.next() ;
		return data;
	}
}
