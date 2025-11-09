package fibonacci;

import java.util.Scanner; 

public class Fibonacci {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("How many Fibonacci terms do you want to calculate? ");
        
        int count = scanner.nextInt();

        int firstTerm = 0;
        int secondTerm = 1;

        System.out.println("Fibonacci Sequence (first " + count + " terms):");

        if (count <= 0) {
            System.out.println("Please enter a positive number (greater than 0).");
        } else {
          
            for (int i = 1; i <= count; i++) {
                
              
                System.out.print(firstTerm + " ");

                int nextTerm = firstTerm + secondTerm;
                
                firstTerm = secondTerm;
                secondTerm = nextTerm;
            }
        }
        
        scanner.close();
    }
}
