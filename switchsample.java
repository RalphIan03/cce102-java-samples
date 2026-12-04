import java.nio.channels.Pipe.SourceChannel;
import java.util.*;

public class switchsample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year_lvl = 0;
        
        System.out.print("Enter your year level: ");
        year_lvl = sc.nextInt();

        switch(year_lvl){
            case 1:
                System.out.println("You are a Freshmen");
                break;
            case 2:
                System.out.println("You are a Sophomore");
                break;
            case 3: 
                System.out.println("You are a Senior");
                break;
            case 4:
                System.out.println("You are a Senior Citizen");
                break;
            default:
                System.out.println("Hoii Graduate na!");
        }
    }
}
