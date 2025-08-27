
package lec6.pkg1;

import java.util.Scanner;
import java.util.Arrays; 

public class SortAndSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int arr[] = new int[5];

     
        System.out.println("Enter 5 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }

       
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        System.out.print("Enter a number to find: ");
        int target = scanner.nextInt();

       
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        // Kết quả
        if (index != -1) {
            System.out.println("The number " + target + " was found at index " + index + ".");
        } else {
            System.out.println("The number " + target + " was not found in the array.");
        }
    }
}
