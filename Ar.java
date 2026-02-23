import java.util.*;
class Ar
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String args[])
	{
		ArrayList<String> as = new ArrayList<>();
		for(int i=0; i<5; i++)as.add(sc.next());
		/*for(String x:as)
		{
			System.out.println(x);
			if(x.equals("Bob"))
			{
				as.remove(x);
			}
		}*/
		for(int i=4; i>=0; i--)
		{
			System.out.println(as.get(i));
			if(as.get(i).equals("Bob"))
			{
				as.remove(i);
			}
		}
		sc.close(); 
	}
	
}