package CaseStudy;
import java.util.Scanner;
//Assignment 6
//Java Program to reverse chars and numbers

public class Assignment_06 {
    

    static String reverseString(String str) {
      char[] arr = str.toCharArray();
      int start = 0, end = arr.length - 1;

      while (start < end) {  
          char temp = arr[start];
          arr[start] = arr[end];
          arr[end] = temp;

          start++;
          end--;
      }
      return new String(arr);
}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter string: ");
		String str = sc.nextLine();
		
		//calling reverseString method
		String temp = reverseString(str);
		
		System.out.println("After reverse output: "+temp);
		
		
	}

}
