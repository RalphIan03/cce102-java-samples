import java.util.Scanner;

public class arraywithinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quant = 0;

        System.out.print("Please enter Number of values to be inputted: ");
        quant = sc.nextInt();

        int[]numbers = new int[quant];
        int total = 0; 

        //INput loop
        for(int i = 0; i < numbers.length; i++){
            System.out.print("Enter Value " + (i+1) + ": ");
            numbers[i] = sc.nextInt();
        }

        for(int i = 0; i< numbers.length; i++){
            System.out.print(numbers[i] + ", ");
            total+=numbers[i];
        }

        System.out.println("\nThe total is: "+ total);
    }
}
