// The Accumulator: Use a loop to calculate the sum of all numbers from 1 to 100. Print the final sum.

public class Accumulator{
  public static void main(String[] args){
    int sum = 0;
    for(int index = 0; index <= 100; index++){
      sum += index;
    }
    System.out.print(sum);
    
    }
}
