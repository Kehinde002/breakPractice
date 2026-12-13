// 7. List Greeting: Create a list of 5 names. Use a loop to iterate through the list and print "Hello, [Name]!" for each.

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

public class Greeting{
  public static void main(String[] args){
    List<String> names = new  ArrayList<>(Arrays.asList("Tunde","Matthew","John","Phillip","Rice"));
      for(String name: names){
        System.out.println("Hello, " + name);
  }
  }
  }
