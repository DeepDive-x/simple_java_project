import java.util.Scanner;
import java.util.HashSet;
import java.util.ArrayList;
class EmployeeTrackerApp
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args)
	{
		ArrayList<Integer> dayLog = new ArrayList<>();
		dayLog.add(101);
		dayLog.add(102);
		dayLog.add(101);
		dayLog.add(103);
		dayLog.add(104);
		dayLog.add(102);
		
		HashSet<Integer> unqLog= new HashSet<>(dayLog);
		System.out.println("List of Employee ID's who logged in today");
		System.out.println(unqLog);
	}
}