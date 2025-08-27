package lec6.pkg1;

import java.util.Arrays;
import java.util.Scanner;

public class ConcatenateTwoArrays {

    
    public static int[] concatenate(int[] a1, int[] a2) {
        int[] result = new int[a1.length + a2.length];

      
        for (int i = 0; i < a1.length; i++) {
            result[i] = a1[i];
        }

        
        for (int i = 0; i < a2.length; i++) {
            result[a1.length + i] = a2[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter number of elements for first array: ");
        int n1 = scanner.nextInt();
        int[] a1 = new int[n1];
        System.out.println("Enter " + n1 + " integers for the first array:");
        for (int i = 0; i < n1; i++) {
            a1[i] = scanner.nextInt();
        }

       
        System.out.print("Enter number of elements for second array: ");
        int n2 = scanner.nextInt();
        int[] a2 = new int[n2];
        System.out.println("Enter " + n2 + " integers for the second array:");
        for (int i = 0; i < n2; i++) {
            a2[i] = scanner.nextInt();
        }

       
        int[] newArray = concatenate(a1, a2);

        
        System.out.println("First array: " + Arrays.toString(a1));
        System.out.println("Second array: " + Arrays.toString(a2));
        System.out.println("Concatenated array: " + Arrays.toString(newArray));
    }
}
