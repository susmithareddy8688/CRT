package crt;
import java.util.*;
public class ArrayBinarySearch {
		 public static void main(String[] args) {
		        int[] numbers = {5, 2, 8, 1, 9, 4};
		        Arrays.sort(numbers);
		        System.out.println("Sorted array: " + Arrays.toString(numbers));
		        int target = 8;
		        int index = Arrays.binarySearch(numbers, target);
		        if (index >= 0) {
		            System.out.println(target + " found at index: " + index);
		        } else {
		            System.out.println(target + " not found in the array.");
		            int insertionPoint = -(index + 1);
		            System.out.println("Element should be inserted at index: " + insertionPoint);
		        }
		    
	}

}
