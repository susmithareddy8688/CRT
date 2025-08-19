package crt;

import java.util.Arrays;

public class ResizeArray {
	public static void main(String args[]) {
		 int []OArray= {1,2,3,4,5,6};
		 System.out.println("The original Array is " +Arrays.toString(OArray));
		 System.out.println("The size of the original Array is : " + OArray.length);
		 int newsize=10;
		 int []RArray=Arrays.copyOf(OArray, newsize);
		 System.out.println("The Resized Array is : " + Arrays.toString(RArray));
		 System.out.println("The size of the Resized Array is : " + RArray.length);
}
}