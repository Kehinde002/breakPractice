// Multiplication Table: Ask the user for a number (e.g., 5). Use a loop to print its multiplication table from 1 to 10 (e.g., "5 x 1 = 5").

import java.util.Scanner;

public class MultiplicationTable{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: " );
    int userInput = input.nextInt();
    
    int multiplication = 0;
    for(int index = 1; index <= 10; index++){
      multiplication = userInput * index;
      System.out.println( userInput +" " + "x" + " " + index + " " + "=" + " " + multiplication);
    }
  }
}

