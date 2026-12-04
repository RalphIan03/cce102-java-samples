import java.util.*;

public class nestedif{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int age = 0;
        String gender = "";
        int famem = 0;

        System.out.print("Enter your age: ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your gender: ");
        gender = sc.nextLine();
        System.out.print("Enter No. of Family Members: ");
        famem = sc.nextInt();

        if(age>=18){
            if(gender.equalsIgnoreCase("M")){
                if(famem < 5){
                    System.out.println("You can go to Building A");
                }else{
                    System.out.println("You can go to Building C");
                }
            }else if(gender.equalsIgnoreCase("F")){
                if(famem < 5){
                    System.out.println("You can go to Building B");
                }else{
                    System.out.println("You can go to Building D");
                }
            }else{
                System.out.println("Invalid Input");
            }
        }else if (age<18){
            if(gender.equalsIgnoreCase("M")){
                System.out.println("Use exit A");
            }else if(gender.equalsIgnoreCase("F")){
                System.out.println("Use Exit B");
            }else{
                System.out.println("Invalid input");
            }
        }else{
            System.out.println("Invalid");
        }
    }
}