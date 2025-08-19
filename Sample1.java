package crt;

import java.util.Scanner;

public class Sample1 {
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		for(int i=1;i<=4;i++)
		{
				int a=sc.nextInt();
		        int rev=0;
		        while (a != 0) {
		            int digit = a % 10; 
		            rev = rev * 10 + digit;
		            a /= 10;
		        }
		      
		        while(rev!=0)
		        {
		        	int var = rev%10;
		        	System.out.print(var-1);
		        	rev /= 10;
		        }
		}
	}
}
