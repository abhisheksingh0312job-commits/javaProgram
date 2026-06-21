package ArrayLearn;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {6,2,8,5,3,9,2,1};
		System.out.println(Arrays.toString(arr));
		
		Arrays.sort(arr);
		System.out.println("Sorted array show :"+Arrays.toString(arr));
		
		//Binary Search (array must be searched)
		int number[]= {3,2,6,8,4};
		Arrays.sort(number);
		int index=Arrays.binarySearch(number, 8);
		System.out.println("Sorted array show :"+ index);
		
		//copy array
		int[] copiedarr=Arrays.copyOf(number, number.length);
		System.out.println("Copied Array :" + Arrays.toString(copiedarr));
		
		//copy range
		int subarr[]=Arrays.copyOfRange(copiedarr, 2, 4);
		System.out.println("Copied subarray :"+Arrays.toString(subarr));
		
		//fill array
		int[] fillarray=new int[5];
		Arrays.fill(fillarray,10);
		System.out.println("Filling Array by same number :"+Arrays.toString(fillarray));
		
		//compare array
		boolean result=Arrays.equals(number,copiedarr);
		System.out.println("Arrays equal? "+result);
		

		//Loop 
		System.out.println("Looping through the number array");
		for(int i=0;i<number.length;i++)
		{
			System.out.println(number[i]);
		}
		//Enhance for loop
		System.out.println("Enhance Looping through the number array");
		for(int n:number)
		{
			System.out.println(n);
		}
		
		int[][] twodim= {
				{1,2,3},
				{4,5,6}
		};
		
		//modifying the Array value
		twodim[1][0]=25;
		//printing 2D Array
		System.out.println("============2D Array============");
		for(int i=0;i<twodim.length;i++)
		{
			for(int j=0;j<twodim[i].length;j++)
			{
				System.out.println(twodim[i][j]+" ");
			}
		}
		
		//Stream Array
		int arr1[]= {4,2,8,5,9,0,1};
		//sum using the stream
		int sumarr1=Arrays.stream(arr1).sum();
		System.out.println("Sum of the array is "+sumarr1);
		
		//filter the even number
		Arrays.stream(arr1).filter(n->n%2==0).forEach(n-> System.out.print(n+" "));
		
		

	}

}
