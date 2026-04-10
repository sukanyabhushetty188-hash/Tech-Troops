

import java.util.Scanner;

public class RecommendEngine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean keepgoing = true;

        while (keepgoing) {
            System.out.println(" 1.User likes A \n 2.No history \n 3.Multiple Preferences \n 4.Confliciting data");
            System.out.println("Enter your choice(1 to 4)");
            
            int choice = sc.nextInt();
            
            
            sc.nextLine(); 

            switch (choice) {
                case 1 : System.out.println("Recommends Similar");
                        break;

                case 2 : System.out.println("Popular items");
                         break;
                         
                case 3 : System.out.println("Ranked list");
                         break;
                         
                case 4 : System.out.println("Balanced Suggestion");      
                         break;
                         
                default : System.out.println("You have entered an invalid choice please press any 1 to 4 numbers only..."); 
            } 

            System.out.println("Do you want to continue? yes/no");
            String answer = sc.next();

            if (answer.equalsIgnoreCase("no") || answer.equalsIgnoreCase("n")) {
                keepgoing = false;
                System.out.println("Exiting System... Goodbye!");
            }
        }
    }
}
