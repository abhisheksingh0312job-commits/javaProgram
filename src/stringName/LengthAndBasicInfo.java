package stringName;

import java.util.List;

public class LengthAndBasicInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Length and basic info".indent(50));
		String s="Hello World Guru";
		String s1=" ";
		System.out.println(s.length());
		System.out.println(s1.isBlank()); //check only whitespace
		System.out.println(s1.isEmpty());//only look for the string value
        
		System.out.println("character Access".indent(50));
		System.out.println(s.charAt(2));
		//gives the unicode value
		System.out.println(s.codePointAt(2));
		System.out.println(s.codePointBefore(2));
		System.out.println(s.codePointCount(2, 5));
		
		System.out.println("Comperision Method".indent(50));	
		System.out.println(s.equals("hello"));
		System.out.println(s.equalsIgnoreCase("hello world"));
		System.out.println(s.contentEquals("Hello Worl"));
		
		
		System.out.println("Searching Method".indent(50));	
		System.out.println(s.contains("Hello"));
		System.out.println(s.startsWith("H"));
		System.out.println(s.endsWith("d"));
		System.out.println(s.indexOf("o"));
		System.out.println(s.lastIndexOf("l"));
		
		System.out.println("Substring Method".indent(50));	
		System.out.println(s.substring(3,7));
		System.out.println(s.subSequence(3,7));
		
		System.out.println("Modification Method".indent(50));
		System.out.println(s.concat(" Java Selenium"));
		System.out.println(s.replace("Hello", "Hy"));
		System.out.println(s.replaceAll(s, "Hello Abhishek"));
		System.out.println(s.replaceFirst("H", "A"));
			
	}

}
