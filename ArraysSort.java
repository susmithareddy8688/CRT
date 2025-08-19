package crt;
import java.util.*;
public class ArraysSort {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the no.of Students:");
		int size=s.nextInt();
		int []Marks=new int[size];
        System.out.println("Ente the marks of each Student :");
        for(int i=0;i<size;i++)
        {
        	System.out.println("Marks for Student"+ (i+1) + " :");
        	Marks[i]=s.nextInt();
        }
        Arrays.sort(Marks);
        System.out.println("The marks of students in ascending order is "+Arrays.toString(Marks));
}
}
