//Write a Java program using a for loop to
//  find the sum of all numbers between 1 and 50 that are divisible by 3.
public class Day01_DivisibleByThree {

    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0) {
                sum += i;
            }
        }
        System.out.println("The sum of all numbers between 1 and 50 that are divisible by 3 is: " + sum);
    }

}