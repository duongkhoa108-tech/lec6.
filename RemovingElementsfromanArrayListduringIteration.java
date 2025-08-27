
package lec6;
import java.util.ArrayList;
import java.util.Arrays;

public class RemovingElementsfromanArrayListduringIteration {
  public static void main(String[]args){
      ArrayList<Integer> List = new ArrayList <> (Arrays.asList(10,60,25,80,5,95));
      System.out.println("Original List:"+List);
      for(int i = List.size() -1;i>=0;i--){
          if(List.get(i)>50){
              List.remove(i);
      }
  }  
System.out.println("List after removing elements>50:"+List);
  }
}