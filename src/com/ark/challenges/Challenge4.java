package com.ark.challenges;

import java.util.Scanner;

public class Challenge4 {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        
		System.out.println("Enter any number : ");
    	int number = scanner.nextInt();
        
        if (number > 0) {
        	System.out.println("the number " + number + " positive.");
		} else if (number >= 12 && number <= 17) {
        	System.out.println("the number " + number + " negative.");
		} else {
        	System.out.println("Zero");
		}
	}
}
