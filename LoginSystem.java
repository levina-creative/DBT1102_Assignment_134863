import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int correctStudentNumber = 134863;
        String correctPassword = "java123";

        int studentNumber;
        String password;

        do {
            System.out.print("Enter student number: ");
            studentNumber = input.nextInt();

            System.out.print("Enter password: ");
            password = input.next();

        } while (studentNumber != correctStudentNumber ||
                !password.equals(correctPassword));

        System.out.println("Access Granted");

        input.close();
    }
}
