import java.util.Scanner;

public class inputssample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int x = 0;
        double y = 0;
        String b = "";

        System.out.print("Enter a number: ");
        x = sc.nextInt();
        System.out.print("Enter a decimal number: ");
        y = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter a word: ");
        b = sc.nextLine(); 

        System.out.println(x);
        System.out.println(y);
        System.out.println(b);

        

    }
}
