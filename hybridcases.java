import java.util.*;

public class hybridcases {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double grade;
        char grade_letter;

        System.out.print("Please Enter your Grade: ");
        grade = sc.nextDouble();

        if(grade >100){
            System.out.println("Grade not valid");
            grade_letter = 'x';
        }else if(grade >= 96){
            grade_letter = 'A';
        }else if(grade >= 91){
            grade_letter = 'B';
        }else if(grade >= 86){
            grade_letter = 'C';
        }else if(grade >= 81){
            grade_letter = 'D';
        }else{
            grade_letter = 'F';
        }

        switch (grade_letter){
            case 'A':
                System.out.println("Your Grade is "+ grade_letter + " which is Excellent");
                break;
            case 'B':
                System.out.println("Your Grade is "+ grade_letter + " which is Good");
                break;
            case 'C':
                System.out.println("Your Grade is "+ grade_letter + " which is Fair");
                break;
            case 'D':
                System.out.println("Your Grade is "+ grade_letter + " which is Ok");
                break;
            case 'F':
                System.out.println("Your Grade is "+ grade_letter + " which is Not Good");
                break;
            default:
               
        }
    }
}
