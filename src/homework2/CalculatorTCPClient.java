package homework2;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorTCPClient {

    public static void main(String[] args) {

        final int PORT = 9090;
        final String ADDRESS = "localhost";

        try (Socket socket = new Socket(ADDRESS, PORT)) {

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            while (true) {

                System.out.print("Enter expression (num op num) or 'close' to exit: ");
                String expression = scanner.nextLine();

                out.println(expression); // שליחה לשרת

                if (expression.equalsIgnoreCase("close")) {
                    System.out.println("Client closed.");
                    break;
                }

                String result = in.readLine(); // קבלת תוצאה מהשרת
                System.out.println(expression + " = " + result);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
