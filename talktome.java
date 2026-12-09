import java.util.*;

public class talktome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String myinput = "";
        do {
            System.out.print("Enter text: ");
            myinput = sc.nextLine();
            if (myinput.equalsIgnoreCase("hi")) {
                System.out.println("Hello my friend");
            } else if (myinput.equalsIgnoreCase("How are you?")) {
                System.out.println("Im Good Thank you");
            } else if (myinput.equalsIgnoreCase("I love you")) {
                System.out.println("Tiya kalood");
            } else if (myinput.equalsIgnoreCase("")) {
                System.out.println("Bye");
            } else {
                System.out.println("Sorry I dont understand you");
            }
        } while (!myinput.equals(""));

    }
}
