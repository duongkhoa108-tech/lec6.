package lec6;

import java.util.Scanner;

public class CharacterFrequencyArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Enter a string (lowercase letters only): ");
        String input = scanner.nextLine();

       
        int[] freq = new int[26];

     
        for (char c : input.toCharArray()) {
            if (c >= 'a' && c <= 'z') {   
                freq[c - 'a']++;          
            }
        }

    
        System.out.println("Character frequencies:");
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                char letter = (char) (i + 'a');
                System.out.println(letter + ": " + freq[i]);
            }
        }

        scanner.close();
    }
}
