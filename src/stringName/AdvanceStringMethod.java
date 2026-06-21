package stringName;

import java.util.Arrays;

public class AdvanceStringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="A-B-C-D";
		String[] s=str.split("-");
		for(String value:s)
		{
			System.out.println(value);
		}
		
		System.out.println(Arrays.toString(s));
		
		System.out.println("Conversion Method".indent(50));
		System.out.println(String.valueOf(123));
		System.out.println(Integer.parseInt("123"));
		
		
		

	}

}
