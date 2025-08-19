package array_strings;
import java.util.Arrays;
public class fill_method {
	public static void main(String args[])
	{
	int[] b = {1,  2, 3,4, 5};
	Arrays.fill(b, 1, 4, 0);  // Fill from index 1 to 3 with 0
	System.out.println(Arrays.toString(b));// [1, 0, 0, 0, 5]
	String[] s1= {"lavs","pooja","shashu"};
	Arrays.fill(s1, 0,2 ,"unknown");
	System.out.println(Arrays.toString(s1));
		
	
	
//binary search
	int[]a= {2,7,8,4,5};
	Arrays.sort(a);
	System.out.println(Arrays.binarySearch(a, 8));
//reverse the array
	for(int i=a.length-1;i>=0;i--)
	{
		System.out.print(a[i]);
	}
	System.out.println("\n");
// find frequency -> sort arrays ,hen count occurences
	{
		
	}
	String s="LAVANYA";
	System.out.println("length is:"+s.length());
}
}
