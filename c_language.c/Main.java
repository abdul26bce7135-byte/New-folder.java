import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            char operator = scanner.next().charAt(0);
            switch  (operator){
                case '+' -> System.out.println(a + b);
                case '-' -> System.out.println(a - b);
                case  '*' -> System.out.println(a * b);
                case '/' -> {
                    if (b != 0) {
                        System.out.println(a / b);
                    } else {
                        System.out.println("Error: Division by zero");
                    }
                }
                default -> System.out.println("Error: Invalid operator");
                
            }
        }
  } 
}
 