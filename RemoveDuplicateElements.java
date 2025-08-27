package lec6.pkg1;

import java.util.ArrayList;
import java.util.Scanner;

 public class RemoveDuplicateElements{
    
  
    public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int num : list) {
            if (!result.contains(num)) {   
                result.add(num);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }

        System.out.println("Original list: " + numbers);
        ArrayList<Integer> noDuplicates = removeDuplicates(numbers);
        System.out.println("List after removing duplicates: " + noDuplicates);
    }
}