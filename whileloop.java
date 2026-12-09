import java.util.Scanner;

public class whileloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input_text="";

        while(!input_text.equals("end")){
            System.out.println("Hello "+ input_text);
            input_text = sc.nextLine(); 
        }

        
        // int x = 1; 
        // while(x <=10){
        //     System.out.println("Hello World "+ x);
        //     x++;
        // }
    }
}
