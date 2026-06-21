package stringName;

public class CountOccuranceOfCharacter {
	
	public static void main(String[] args) {
	String d="banana";
	String c="n";
	int count=0;
	char[] data=d.toCharArray();
	for(char cm: data)
	{
		
		if (Character.toString(cm).equals(c))
		{
			count++;
		}
	}
	System.out.println("Count of a is :"+count);
	}
}


