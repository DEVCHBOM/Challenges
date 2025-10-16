package com.ark.challenges;

public class Challenge5 {
	
	private static String vowel = "aeouiAEOUI";
    private static String result = "";
	private static String letter = "Ceci est une phrase de test du code de codingame de arkx";
	
	public static void main(String[] args) {
		
	    for(var i = 0; i <letter.length() ; i++) {
	    	String[] letters = letter.split(" ");
	        if(letters[1].contains(vowel)) {
	            System.out.println("vowel");
	        } else {
	            System.out.println("consonant");
	        }
	    }
	}

}
