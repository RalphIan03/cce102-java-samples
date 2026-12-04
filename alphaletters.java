import java.util.*;

public class alphaletters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String inputvalue = sc.nextLine();

        int number = 1;

        for (int i = 0; i < inputvalue.length(); i++) {

            if (Character.isLetter(inputvalue.charAt(i))) {
                char converted = Character.toUpperCase(inputvalue.charAt(i));
                char cyphered = (char) (converted + number - 1);

                // if (cyphered - 'A' + 2 > 26) {
                //     number = 26 - (converted - 'A' + 2);
                // }else{
                //     number = converted - 'A'+2;
                // }

                System.out.println(converted - 'A'+2);

                number = converted - 'A'+2;

                System.out.println(number);
                System.out.print(cyphered);
            } else {
                System.out.print(inputvalue.charAt(i));
            }

        }
    }
}