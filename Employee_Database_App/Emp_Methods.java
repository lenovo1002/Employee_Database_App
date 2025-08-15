package Employee_Database_App;

public interface Emp_Methods {
	
	String addEmp (int empno , String ename , String job , long sal , int deptno) ;
	void viewEmp() ;
	void viewEmpById(int empno) ;
	void updateEmp(int empno ,String col ,String data) ;
	void deleteEmp(int empno) ;

}
