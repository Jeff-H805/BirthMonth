import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int birthMonth = 0;
        String trash = "";
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your birth month (1-12): ");
        if (in.hasNextInt()) { //
            birthMonth = in.nextInt();
            in.nextLine();  // Consume newline left-over

            if (birthMonth >= 1 && birthMonth <= 12) {
                System.out.println("Your birth month is " + birthMonth);
            } else {
                System.out.println("Invalid month number: " + birthMonth);
                System.out.println("Exiting... Run the program");
                System.exit(0);
            }

        } else { // Malformed string is not a valid int
            trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
            System.out.println("Exiting... Run the program");
            System.exit(0);
        }

        in.close();
    }
}


