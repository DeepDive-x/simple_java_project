import java.util.*;
class CartApp
{
	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args)
	{
		HashMap<String, Double> item = new HashMap<>();
		item.put("milk",100.0);
		item.put("Biscuit",10.0);
		item.put("chocolate",200.0);
		item.put("phone",1000.0);
		
		System.out.println("before blak friday sale ");
		for(Map.Entry<String, Double> product:item.entrySet())
		{
			System.out.println(product.getKey()+"     "+product.getValue());
		}
		 
		for(Map.Entry<String, Double> product:item.entrySet())
		{
			if(product.getValue()>100)
			{
				product.setValue(product.getValue()*0.8);
			}
		}
		
		System.out.println("after blak friday sale ");
		for(Map.Entry<String, Double> product:item.entrySet())
		{
			System.out.println(product.getKey()+"     "+product.getValue());
		}
		
	}
}
