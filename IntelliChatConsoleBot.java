import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class IntelliChatConsoleBot {

    public static void main(String[] args) {

        String userMessage;

        System.out.println("=================================");
        System.out.println("      IntelliChat AI Bot");
        System.out.println("=================================");

        System.out.println("Bot : Hello! I am IntelliChat.");
        System.out.println("Bot : Type 'exit' to stop chatting.\n");

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {

                System.out.print("You : ");
                userMessage = sc.nextLine().toLowerCase();

            // Exit Condition
            if (userMessage.equals("exit")) {

                System.out.println("Bot : Goodbye! Have a nice day.");
                break;
            }

            // Greetings
            else if (userMessage.contains("hello") ||
                     userMessage.contains("hi")) {

                System.out.println("Bot : Hello! How can I help you?");
            }

            // Asking About Java
            else if (userMessage.contains("java")) {

                System.out.println(
                    "Bot : Java is an object-oriented programming language.");
            }

            // Asking Time
            else if (userMessage.contains("time")) {

                System.out.println(
                    "Bot : Current Time is " + LocalTime.now());
            }

            // Asking Date
            else if (userMessage.contains("date")) {

                System.out.println(
                    "Bot : Today's Date is " + LocalDate.now());
            }

            // Asking Name
            else if (userMessage.contains("your name")) {

                System.out.println(
                    "Bot : My name is IntelliChat Bot.");
            }

            // Asking About AI
            else if (userMessage.contains("ai")) {

                System.out.println(
                    "Bot : AI stands for Artificial Intelligence.");
            }

            // Unknown Question
            else {

                System.out.println(
                    "Bot : Sorry, I don't understand that yet.");
            }
        }

        sc.close();
    }
 }
}