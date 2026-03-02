// mock sort question
import java.util.Scanner;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main
{
    
	public static void main(String[] args) {
	    int arr[] ={93, 36, 72, 36, 93, 72, 93, 36, 93, 93};
	    Map <Integer,Integer> freq = new HashMap<>();
	    for(int x: arr)
	    {
	        freq.put(x, freq.getOrDefault(x,0)+1);
	    }
	    ArrayList<Integer> odd= new ArrayList<>();
	    ArrayList<Integer> even= new ArrayList<>();
	    for(int x:freq.keySet())
	    {
	        int f=freq.get(x);
	        if(f%2==0)even.add(x);
	        else odd.add(x);
	    }
	    odd.sort((i,j) -> freq.get(i)> freq.get(j)? -1: 1);
	    even.sort((i,j) -> freq.get(i)> freq.get(j)? 1: -1);
	    
	   
	   System.out.println(freq);
	   System.out.println("\n");
	   for(int x:odd)
	   {
	       System.out.println(x+" ==> "+freq.get(x));
	   }
	   for(int x:even)
	   {
	       System.out.println(x+" ==> "+freq.get(x));
	   }
	}
}