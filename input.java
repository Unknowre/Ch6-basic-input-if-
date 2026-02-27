import java.util.Scanner;
import java.time.LocalDate;

void main() {

    try (Scanner input = new Scanner(System.in)) {

        IO.print("Enter your name: ");
        String name = input.nextLine();

        IO.print("Enter your birth year (yyyy): ");
        int birthYear = input.nextInt();
        input.nextLine(); // clear buffer

        IO.print("Are you Thai People? (y/n): ");
        String nationalityInput = input.nextLine().trim().toLowerCase();
        boolean isThaiNationality = nationalityInput.equals("y");

        int currentYear = LocalDate.now().getYear();
        int age = currentYear - birthYear;

        IO.println("Today is year: " + currentYear);
        IO.println("Your name is: " + name);
        IO.println("Your age: " + age);

        boolean isEligibleToVote = (age >= 18) && isThaiNationality;

        if (isEligibleToVote) {
            IO.println("You have the right to vote.");
        } else {
            IO.println("You can't vote.");
        }

    } catch (Exception e) {
        IO.println("Invalid input.");
    }
}