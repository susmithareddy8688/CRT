package crt;

import java.util.Scanner;
public class Box{
public static void main(String args[])
{
	Scanner sc=new Scanner(System.in);
	int a[]= {7,8,1,3,2,6,9,5,4};
	int count=0;
	for(int i=0;i<a.length;i++)
	{
     
	  System.out.print(a[i]*a[i]+" ");
	  if(i==2||i==5)
	  {
		  System.out.println(" ");
	  }

	}
}
}