package stringName;

public class Palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="madam";
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			rev+=s.charAt(i);
		}
		//first option
		if(s.equals(rev))
		{
			System.out.println("Palindrom");
		}
		else {
			System.out.println("Not a palindrom");
		}
		//Second option 
		String result=s.equals(rev)?"Palindrom":"Not a Palindrom";
		System.out.println(result);

	}

}
