package crt;
import java.util.*;
public class EqualArrays {
	public static void main(String args[]) {
		int[] a1= {1,0,3,4};
		int[] a2= {1,2,3,4};
		int [] a3= {3,4,5,64,5};
		if(Arrays.equals(a1 , a2))
		{
			System.out.println (" Two Arrays are equal ");
		}
		else
		{
			System.out.println("Two arrays are not equal");
		}
		if(Arrays.equals(a1 , a3))
		{
			System.out.println (" Two Arrays are equal ");
		}
		else
		{
			System.out.println("Two arrays are not equal");
		}
		
	}

}
