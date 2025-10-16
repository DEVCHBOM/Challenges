package com.ark.challenges;

import java.util.Scanner;

public class Challenge5v2 {
	
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

		System.out.println("Entre character : ");
		char character = scanner.next().charAt(0);
		character = Character.toLowerCase(character);
		
		if (character >= 'a' && character <= 'z') {
			switch (character) {
			case 'a':
			case 'e':
			case 'o':
			case 'i':
			case 'u':
				System.out.println("Vowel.");
				break;

			default:
				System.out.println("Consonant.");
			}
		}
		else {
			System.out.println("Entre character.");
		}
				
	}

}
