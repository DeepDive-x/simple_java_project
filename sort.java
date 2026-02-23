import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
class sort
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String args[])
	{
		
		Comparator<String> cmp = new Comparator<String>()
	{
		public int compare(String i, String j)
		{
			if(i.length() > j.length())return 1;
			else if(i.length() == j.length())return i.compareTo(j);
			else return -1;
		}
	};
		ArrayList<String> st= new ArrayList<>();
		st.add("kitttu");
		st.add("abij");
		st.add("abhi");
		st.add("balu");
		st.add("jay");
		st.add("donkey");
		st.add("hi");
		
		Collections.sort(st, cmp);
		System.out.println(st);
	}
}