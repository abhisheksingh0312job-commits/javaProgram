package stringName;




public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Java";
		String rev="";
		/*
		for(int i=0;i<=s.length()-1;i++)
		{
			System.out.println(s.charAt(i));
		}
		*/
		for(int i=s.length()-1;i>=0;i--)
		{
			char m=s.charAt(i);
			rev+=(String.valueOf(m));	
		}
		System.out.println(rev);
	}

}
