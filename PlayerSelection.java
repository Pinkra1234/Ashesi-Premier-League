//Team Selection Simulator
import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
//Player details
        Scanner input = new Scanner(System.in);
        System.out.print("Player name: ");
        String name = input.nextLine();
        System.out.print("Age: ");
        int age = input.nextInt();
        System.out.print("Height(in metres): ");
        double height = input.nextDouble();
        System.out.print("Weight(in pounds): ");
        int weight = input.nextInt();
        System.out.print("The Jersey Number: ");
        int jerseyNumber = input.nextInt();
//Conversion

        double pound = 0.45359237;
        int metre = 100;
        double kilogram = pound * weight;
        double centimeter = height * metre;
        boolean isEligible = (age >= 18) && (age <= 35) && (weight < 90);
       boolean player = age >= 20 && age <= 30;
       boolean line = (player && isEligible);



//REPORT
        System.out.println(" ");
        System.out.println("PLAYER REPORT: ");
        System.out.println("Name: " + name);
        if (age < 20) {
            System.out.println("Age: "+ age + ",Rising Star");
        } else if (age >= 20 && age <= 30) {
            System.out.println("Age: " + age + ",Prime Player");
        } else {
            System.out.println("Age" + age + ",Veteran");
        }
        System.out.println("Height in centimeters: " + (int) centimeter + "cm");
        System.out.println("Weight in kilogram :" + (int) kilogram + "kg");
        System.out.println("The Jersey Number: " + jerseyNumber);

//Positions
        String positions;
        switch (jerseyNumber) {
            case 1:
                System.out.println("Position: Goalkeeper");
                break;
            case 2, 5:
                System.out.println("Position: Defender");
                break;
            case 6, 8:
                System.out.println("Position: Midfielder");
                break;
            case 7, 11:
                System.out.println("Position: Winger");
                break;
            case 9:
                System.out.println("Position: Striker");
                break;
            case 10:
                System.out.println("Position: Playmaker");
                break;
            default:
                System.out.println("Position: Player position not found");

        }
//Attackers
        if (jerseyNumber == 7  || jerseyNumber == 9 || jerseyNumber == 11) {
            System.out.println("ATTACKER: Yes");
        } else  {
            System.out.println("ATTACKER: No");
        }

//Eligibility
        if (isEligible) {
            System.out.println("Eligibility: Eligible");
        } else {
            System.out.println("Eligibility: Not Eligible");
        }
//Line Up
        if (line) {
            System.out.println("Line Up: Starting line up");
        } else {
            System.out.println("Line Up: Has been Benched");
        }
//Final Decision
            String decision = ((age >= 18) && (age <= 35)) && (weight < 90) ? "Play" : "Rest";
            System.out.println("Final decision: " + decision);

    }
}




