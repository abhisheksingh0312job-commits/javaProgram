package ArrayLearn;

public class ArrayCollection1 {
	
	public static void main(String[] args)
	{
		int[] arr= {4,5,6,7,8,9};
		
		//iterating through the array
		for(int i=0;i<arr.length;i++)
		{
			System.out.println((arr[i]*2));
		}
		System.out.println("===========================================");
		for(int a:arr)
		{
			System.out.println(a);
		}
	}

}
