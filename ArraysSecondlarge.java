package crt;
import java.util.*;
public class ArraysSecondlarge {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			System.out.println("Enter the no.of Students:");
			int size=s.nextInt();
			if(size<2)
			{
				System.out.println("Size must have more than two elements to find largest element..!");
				return;
			}
			int []Marks=new int[size];
	        System.out.println("Ente the marks of each Student :");
	        for(int i=0;i<size;i++)
	        {
	        	System.out.println("Marks for Student"+ (i+1) + " :");
	        	Marks[i]=s.nextInt();
	        }
	        Arrays.sort(Marks);
	        System.out.println("The Elements in Ascending order is : " + Arrays.toString(Marks));
	        int SecondLargest=Marks[Marks.length-2];
	        System.out.println("The Second largest element is"+ SecondLargest);
	        
	}
}
