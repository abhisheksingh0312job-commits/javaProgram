package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IterateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<Integer> data=new HashSet<>();
		data.add(12);
		data.add(10);
		data.add(25);
		data.add(null);
		
		System.out.println(data.toString());
		
		Iterator<Integer> it=data.iterator();
		while(it.hasNext())
		{
			
			if(it.next()==null)
			{
				System.out.println("Set Contian one Null Value");
			}

		}
	}
	
	

}
