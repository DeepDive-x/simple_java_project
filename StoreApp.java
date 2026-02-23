import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
class StoreApp
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String args[])
	{
		HashMap<Integer,Cart> items = new HashMap<>();
		items.put(1,new Cart("phone",20000));
		items.put(2,new Cart("Tab",40000));
		items.put(3,new Cart("Bluetooth",1000));
		items.put(4,new Cart("Ring",10000));
		items.put(5,new Cart("laptop",80000));
		
		System.out.println("Befor Black Friday ");
		for(Map.Entry<Integer,Cart> myList : items.entrySet())
		{
			System.out.println("Discount applied : "+myList.getKey()+" ==> "+myList.getValue());
		}
		
		System.out.println("\n\nAfter Black Friday ");
		for(Map.Entry<Integer,Cart> myList : items.entrySet())
		{
			Cart item = myList.getValue();
			
			if(item.getPrice()>20000)
			{
				item.applyDiscount();
				System.out.println("Discount applied : "+myList.getKey()+" ==> "+myList.getValue());
			}
		}
	}
	
}
class Cart
{
	private String name;
	private int cost;
	
	public Cart(String n,int m)
	{
		this.name=n;
		this.cost=m;
	}
	
	public int getPrice()
	{
		return this.cost;
	}
	
	public void applyDiscount()
	{
		this.cost=(int)(cost*0.8);
	}
	
	public String toString()
	{
		return " "+name+" "+cost;
	}
}