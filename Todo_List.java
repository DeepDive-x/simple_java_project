import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;
public class Todo_List
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String args[])
	{
		menu();
	}	
	public static int menu()
	{
		System.out.println("Enter u r choice \n\n1. To add new Task.\n2. To remove a Task.\n3. To display Tasks\n4. Exit.");
		int ch= sc.nextInt();
		
		ArrayList<String>todo = new ArrayList<>();
		if(ch==1)
		{
			
			add(todo);
		}	
		else if(ch==2)delete(todo);
		else if(ch==3)display(todo);
		else 
		{
			System.out.println("choice for exit");
			return 0;
		}
		return 0;
	}
	public static void add(ArrayList<String> todo)
	{System.out.println("Adding new elements!");
		String input=sc.nextLine();
		todo.add(input);
	}
		
	public static void delete(ArrayList<String> todo)
	{
		display(todo);
		int n=sc.nextInt();
		if(!todo.isEmpty())
		{
		for(int j=1; j<=todo.size(); j++)
		{
			if(j==n)
				todo.remove(j);
		}
		}
		
	}
	public static void display(ArrayList<String> todo)
	{
		boolean k=false;
		Iterator itr = todo.iterator();
			int i=1;
			while(itr.hasNext())
			{
				k=true;
				System.out.println(i++ +"  "+itr.next());
			}
			if(!k)System.out.println("Add a Task first!");
		
		
	}
	
}