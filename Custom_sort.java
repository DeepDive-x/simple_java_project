import java.util.*;
class Custom_sort 
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args)
	{
		/*Comparator<Employee> emp = new Comparator<Employee>()
		{
			public int compare(Employee i,Employee j)
			{
				if(i.getSalary()>j.getSalary())return -1;
				else return 1;
			}
		};*/
		//Comparator<Employee> emp =(i,j)->i.getSalary()>j.getSalary()?-1:1;
		 ArrayList<Employee> as = new ArrayList<>();
		 as.add(new Employee("abhi", 50000.0, 101));
		 as.add(new Employee("balu", 30000.0, 102));
		 as.add(new Employee("cherry", 40000.0, 103));
		 as.add(new Employee("dragon", 60000.0, 104));
		 as.add(new Employee("esha", 70000.0, 105));
		 
		 //Collections.sort(as, emp);
		 Collections.sort(as);
		
		 for(Employee x:as)
		 {System.out.println("==============================================");
			System.out.println(x);
			System.out.println("==============================================");
		 }
	}
}
class Employee implements Comparable<Employee>
{
	private String name;
	private double salary;
	private int id;

	public Employee(String nm, double sl, int id)
	{
		this.name=nm;
		this.salary=sl;
		this.id=id;
	}
	public double getSalary()
	{
		return salary;
	}
	
	public String toString()
	{
		return "Employee name: "+name+"\nSalary: "+salary+"\nEmployee id: "+id;
	}
	@Override
	public int compareTo(Employee that)
	{
		return Double.compare(that.salary, this.salary);
	}
}


/*
The 2 Ways to Fix It (The "Pro" Way)
1. The Safe Way (Using Double's built-in comparison)

	Double.compare automatically handles > , < , and == perfectly!
	We swap j and i to make it descending.

	"Comparator<Employee> emp = (i, j) -> Double.compare(j.getSalary(), i.getSalary());"
	
	
2. The Industry Standard (Method References)

	Reads like English: "Compare by Double, using getSalary, and reverse it."

	"Comparator<Employee> emp = Comparator.comparingDouble(Employee::getSalary).reversed();"
*/