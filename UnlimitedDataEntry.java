package lec6.pkg1;
import java.util.ArrayList;
import java.util.Scanner;

public class UnlimitedDataEntry {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;

        System.out.println("Enter numbers (enter -1 to stop):");
        while (true) {
            int num = scanner.nextInt();
            if (num == -1) {
                break;
            }
            numbers.add(num);
            sum += num;
        }

        System.out.println("Numbers entered: " + numbers);
        System.out.println("The sum is: " + sum);
    }
}