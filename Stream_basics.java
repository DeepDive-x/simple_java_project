import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.*;
class Stream_basics
{
	public static void main(String [] args)
	{
		ArrayList<String> names = new ArrayList<>();
		names.add("abhi");
		names.add("Balu");
		names.add("CHERRY");
		names.add("dragon");
		
		List<String> cleanNames= names.stream()
									  .map(n ->n.toUpperCase())
									  .collect(Collectors.toList());
									  
		System.out.println(cleanNames);
	}
}