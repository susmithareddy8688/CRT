package crt;


	import java.util.Arrays;
	import java.util.Scanner;

	public class Array {
	    public static void main(String[] args) {
	    	Scanner s=new Scanner(System.in);
	    	System.out.println("Enter the No.of elements : ");
	    	int size=s.nextInt();
	    	System.out.println("The "+ size + " Elements are:");
	    	int []Array=new int[size];
	    	for(int i=0;i<size;i++)
	    	{
	    		System.out.println("Element" + (i+1) + " is :");
	    		Array[i]=s.nextInt();
	    	}
	    	System.out.println("The Array Elements are :"+Arrays.toString(Array));
	    }
	}

