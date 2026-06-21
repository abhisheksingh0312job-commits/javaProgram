package stringName;

public class CountVowelsAndConsunent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String data="Welcome to Java Selenium Programming";
		int vowel=0,cons=0;
		for(char ch:data.toCharArray())
		{
			if("aeiouAEIOU".contains(String.valueOf(ch)))
			{
				vowel+=1;
			}
			else
			{
				cons++;
			}
		}
		System.out.println("Consunent count :"+cons+"\nvowel count :"+ vowel);

	}

}
