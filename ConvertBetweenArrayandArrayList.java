package lec6;
import java.util.ArrayList;
import java.util.Arrays;

public class ConvertBetweenArrayandArrayList {

    
    public static ArrayList<String> arrayToArrayList(String[] array) {
        ArrayList<String> list = new ArrayList<>();
        for (String s : array) {
            list.add(s);
        }
        return list;
    }

    
    public static String[] arrayListToArray(ArrayList<String> list) {
        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
       
        String[] arr1 = {"Ann", "Bob"};
        ArrayList<String> list1 = arrayToArrayList(arr1);
        System.out.println("Array to ArrayList: " + list1);

        
        ArrayList<String> list2 = new ArrayList<>(Arrays.asList("Charles", "David"));
        String[] arr2 = arrayListToArray(list2);
        System.out.println("ArrayList to Array: " + Arrays.toString(arr2));
    }
}
