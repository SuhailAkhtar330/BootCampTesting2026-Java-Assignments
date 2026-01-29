package CaseStudy;

import java.util.Scanner;

//Assignment 5
//Java program using fibonacci series

public class Fibonacci_Assignment_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number to generate fibonacci Series: ");
		int n = sc.nextInt();
		sc.close();
		
		int first = 0;
		int second = 1;
		int third;
		
		System.out.print(first +" "+second +" ");
		
		
		for(int i=2; i<=n; i++) {
			third = first + second;
			System.out.print(third);
			System.out.print(" ");
			first = second;
			second = third;
		}
		
		

	}

}
