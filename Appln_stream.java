import java.util.*;
import java.util.stream.Collectors;
class Appln_stream
{
	public static void main(String[] args)
	{
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);
		numbers.add(7);
		numbers.add(8);
		numbers.add(9);
		numbers.add(2);
		
		List<Integer> evenNumbers = numbers.stream()
										   .filter(n -> n%2 == 0)
										   .collect(Collectors.toList());
										   
		System.out.println(evenNumbers);	
		System.out.println(numbers);
	}
}