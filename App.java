import java.util.*;
class Employee
{
	private String name;
	private int id;
	private double salary;
	
	public Employee(String n, int id, double s)
	{
		this.name=n;
		this.id=id;
		this.salary=s;
	}
	public String get()
	{
		return name+" "+id;
	}
	public double get_sal()
	{
		return salary;
	}
	public void set_sal(double sal)
	{
		this.salary=sal;
	}
	public String toString()
	{
		return name+" - "+id+" - "+salary;
	}
}
class App
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String args[])
	{
		ArrayList <Employee> emp= new ArrayList<>();
		for(int i=0; i<1; i++)
		{
			emp.add(new Employee(sc.next(),sc.nextInt(),sc.nextDouble()));
			System.out.println("============================");
		}
		System.out.println("Employees above 40000 salary");
		for(Employee x:emp)
		{
			if(x.get_sal()>40000)
			{System.out.println(x);
			}
		}
		
		System.out.println("\nHike of employees by 10%");
		for(Employee x:emp)
		{
			double req_sal=x.get_sal();
			if(req_sal<40000)
			{
				req_sal=req_sal+req_sal*0.1;
				x.set_sal(req_sal);
				System.out.println(x);
			}
		}
		
	}
}