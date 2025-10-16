package com.ark.challenges;

import java.util.Scanner;

public class Challange3 {
	
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        int current_hour = -1;	
        while (current_hour >= 24 || current_hour < 0) 
        {
        	System.out.println("Enter the current hour : ");
        	current_hour = scanner.nextInt();	
		}
        if (current_hour >= 5 && current_hour <= 11) {
        	System.out.println("Good morning.");
		} else if (current_hour >= 12 && current_hour <= 17) {
			System.out.println("Good afternoon.");
		} else if (current_hour >= 18 && current_hour <= 23) {
			System.out.println("Good evening.");
		}else {
			System.out.println("Good night.");
		}
		
	}

}
