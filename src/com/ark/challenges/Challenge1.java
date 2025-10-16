package com.ark.challenges;

import java.util.Scanner;

public class Challenge1 {
	
	private static final float PI = 3.14f;
	private static int age = 26;
	private static String firstName = "Ratayl";
	private static String lastName = "Zakaria";
	private static int radius = 30;
	private static String favoriteSuperhero = "NULL";
	private static String favoriteQuote = "I think, therefore I am";
	private static int num1 = 10;
	private static int num2 = 5;
	
	
	
	public static void main(String[] args) {
		System.out.println("first name : " + firstName + "\nlast name : " + lastName + "\nage : " + age + "\nfavorite super hero : " + favoriteSuperhero + "\nfavorite quote : " + favoriteQuote);
		
		System.out.println("Addition : " + (num1 + num2));
		System.out.println("Subtraction  : " + (num1 - num2));
		System.out.println("Multiplication  : " + (num1 * num2));
		System.out.println("Division  : " + (num1 / num2));
		if (age < 13) {
			System.out.println("Child");
			
		}else if (age > 13 && age < 19) {
			System.out.println("Teenager");
		}
		else {
			System.out.println("Adult");
		}
		
        Scanner scanner = new Scanner(System.in);
        int score_grade = -1;	
        while (score_grade < 0 || score_grade > 100) 
        {
        	System.out.println("Veuillez saisir  exam score : ");
	        score_grade = scanner.nextInt();	
		}
        
        if (score_grade >= 90 && score_grade <= 100) {
        	System.out.println("Grade A");
		} else if (score_grade >= 80 && score_grade <= 89) {
			System.out.println("Grade B");
		} else if (score_grade >= 70 && score_grade <= 79) {
			System.out.println("Grade C");
		} else if (score_grade >= 60 && score_grade <= 69) {
			System.out.println("Grade D");
		} else if (score_grade >= 0 && score_grade <= 59) {
			System.out.println("Grade F");
		}
       
	}
	
	
	 
}
