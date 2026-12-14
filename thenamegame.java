import java.util.Scanner;

public class thenamegame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter number of names: ");
        int numnames = sc.nextInt();
        sc.nextLine();

        String[] names = new String[numnames];

        //INPUT NAMES
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter Name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        System.out.println("The names: ");
        //OUTPUT NAMES
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + ", ");
        }
        System.out.println();

        //UPDATE NAMES 
        String namechange = "";
        String nametobechange = "";
        do {
            boolean found = false;
            System.out.println("Do you want to change a name? (yes/no) ");
            namechange = sc.nextLine();

            if (namechange.equalsIgnoreCase("yes")) {
                System.out.println("What name? ");
                nametobechange = sc.nextLine();
                for (int i = 0; i < names.length; i++) {
                    if (names[i].equals(nametobechange)) {
                        System.out.println("enter new name for " + names[i]);
                        names[i] = sc.nextLine();
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("Name not found in the list");
                }

                for (int i = 0; i < names.length; i++) {
                    System.out.print(names[i] + ", ");
                }
                System.out.println();
            }
        } while (!namechange.equalsIgnoreCase("no"));

        System.out.println("The names: ");
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + ", ");
        }

    }
}
