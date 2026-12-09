import java.util.*;

public class whilesloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // String items = "";
        int total = 0; 
        int input = 1;

        while (input > 0){
            // System.out.print("Enter Item Name: ");
            // items = sc.nextLine();
            System.out.print("Enter a Number: ");
            input = sc.nextInt();
            total +=input;
        }

        System.out.print("Your Total for all items: "+ total);
        

    }
}
