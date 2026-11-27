package Com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;


class Employee {
	int eid;
	String ename;
	String email;
	double salary;
	String department;

	public Employee(int eid, String ename, String email, double salary, String department) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.email = email;
		this.salary = salary;
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", email=" + email + ", salary=" + salary + ", department="
				+ department + "]";
	}

}

public class EmployeeMang {
	static String Driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "rohan";
	static String pwd = "rohan";
	static Scanner sc = new Scanner(System.in);
	static Connection con = null;

	public static Connection getCon() {
		try {
			Class.forName(Driver);
			con = DriverManager.getConnection(DBurl, uname, pwd);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public static void addEmployee() {
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement("Insert into employeess values(?,?,?,?,?)");

			System.out.println("Enter The eid -> ");
			int eid = Integer.parseInt(sc.nextLine());
		

			System.out.println("Enter The Name ->");
			String name = sc.nextLine();

			System.out.println("Enter The Email");
			String email = sc.nextLine();

			System.out.println("Enter The Salary");
			Double salary = Double.parseDouble(sc.nextLine());

			System.out.println("Enter The Department");
			String dept = sc.nextLine();

			pst.setInt(1, eid);
			pst.setString(2, name);
			pst.setString(3, email);
			pst.setDouble(4, salary);
			pst.setString(5, dept);

			int rowcount1 = pst.executeUpdate();

			if (rowcount1 == 1) {
				System.out.println("Employee Added ->");

			} else {
				System.err.println("Employee Not Added ->");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void updateSalary() {
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement("update employeess set salary = ? where eid = ?");

			System.out.println("Enter Salry to Update ");
			double salary = Double.parseDouble(sc.nextLine());
			System.out.println("Enter The eid ->");
			int eid = Integer.parseInt(sc.nextLine());
		

			pst.setDouble(1, salary);
			pst.setInt(2, eid);
		
			int rowcount = pst.executeUpdate();
			if (rowcount == 1) {
				System.out.println("Employee Salry is Updated ->");
			} else {
				System.err.println("Employee Salry is not Updated Enter Again");
			}

		} catch (SQLException e) {
		    System.out.println(e.getMessage().split("\n")[0]);
		}
	}

	public static void searchEmployee() {
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement("select * from employeess");
			ResultSet res = pst.executeQuery();

			System.out.println("Enter The Eid ");
			int eid = Integer.parseInt(sc.nextLine());
			sc.nextLine();
			boolean flag = false;

			while (res.next()) {
				if (eid == res.getInt(1)) {
					System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getString(3) + " "
							+ res.getDouble(4) + " " + res.getString(5));
					flag = true;
				}
			}

			if (!flag) {
				System.err.println("Eid id Not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void deptEmployee() {
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement("select * from employeess where department = ?");

			System.out.println("Enter The Department");
			String dept = sc.nextLine();
			pst.setString(1, dept);
			ResultSet res = pst.executeQuery();

			boolean flag = false;

			while (res.next()) {

				System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getString(3) + " "
						+ res.getDouble(4) + " " + res.getString(5));
				flag = true;

			}

			if (!flag) {
				System.err.println("Eid id Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void highestEmployeeSalry() {
		try {
			Connection con = getCon();
			String query = "select * from employeess where salary = (select MAX(salary) from employeess)";
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet res = pst.executeQuery();

			while (res.next()) {
				System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getString(3) + " "
						+ res.getDouble(4) + " " + res.getString(5));
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	public static void sortEmployee() {
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement("Select * from employeess");
			ArrayList<Employee> list = new ArrayList<>();

			ResultSet res = pst.executeQuery();
			while (res.next()) {
				 Employee e = new Employee(
		                    res.getInt("eid"),
		                    res.getString("ename"),
		                    res.getString("email"),
		                    res.getDouble("salary"),
		                    res.getString("department"));

				list.add(e);
			}
			Collections.sort(list, new MyComparator());

			for (Employee e : list) {
				System.out.println(e);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void callMethod() {
	   while(true) {
		   System.out.println("\n===== EMPLOYEE MANAGEMENT =====");

	        System.out.println("1. Add Employee");
	        System.out.println("2. Update Salary");
	        System.out.println("3. Search Employee");
	        System.out.println("4. Department-wise Employees");
	        System.out.println("5. Highest Salary Employee");
	        System.out.println("6. Sort Employees");
	        System.out.println("7. Exit");
	        
	        int choice = sc.nextInt();
	        sc.nextLine();
	       switch(choice) {
	       case 1->EmployeeMang.addEmployee();
	       case 2->EmployeeMang.updateSalary();
	       case 3 -> EmployeeMang.searchEmployee();
	       case 4 -> EmployeeMang.deptEmployee();
	       case 5 -> EmployeeMang.highestEmployeeSalry();
	       case 6-> EmployeeMang.sortEmployee();
	       case 7 -> System.exit(0);
	       
	       }
	   }

	}
	public static void main(String[] args) {
		EmployeeMang objEmployeeMang= new EmployeeMang();
		objEmployeeMang.callMethod();
	}

}

class MyComparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		return (int) (o2.salary - o1.salary);
	}

}
