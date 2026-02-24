import java.util.ArrayList;
import java.util.stream.*;
import java.util.List;
class StreamApplication
{
	public static void main(String [] args)
	{
	ArrayList<Employee> EmpData=new ArrayList<>();
	EmpData.add(new Employee("abhi",1,500000.0));
	EmpData.add(new Employee("Balu",2,200000.0));
	EmpData.add(new Employee("Cherry",3,300000.0));
	EmpData.add(new Employee("Dragon",4,700000.0));
	EmpData.add(new Employee("Esha",5,600000.0));
	
	/*List<String> EmpList = EmpData.stream()
								  .filter(n ->n.getSal()> 500000)
								  .map(n ->n.getName())
								  .collect(Collectors.toList());*/
	
	List<String> EmpList = EmpData.stream()
								  .filter(n ->n.getSal()> 500000)
								  .map(Employee::getName)
								  .collect(Collectors.toList());
								 
	System.out.println("Higher Earnings: "+EmpList);							 

	}								  
	
}
class Employee
{
	private double salary;
	private String name;
	private int id;
	
	public Employee(String str,int id, double sal)
	{
		this.salary=sal;
		this.name=str;
		this.id=id;
	}
	
	public double getSal()
	{
		return salary;
	}
	public String getName()
	{
		return name;
	}
	
	public String toString()
	{
		return name+" "+id+" "+salary;
	}
}