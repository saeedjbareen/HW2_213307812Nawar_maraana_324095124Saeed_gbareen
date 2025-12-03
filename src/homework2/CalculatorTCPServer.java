package homework2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculatorTCPServer {

    public static void main(String[] args) {
        final int PORT = 9090;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server is listening on port 9090...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            String expression;

            while ((expression = in.readLine()) != null) {

                if (expression.equalsIgnoreCase("close")) {
                    System.out.println("Client requested to close connection.");
                    out.println("Client closed");
                    break;
                }

                System.out.println("Received expression: " + expression);

                String result = calculate(expression);
                out.println(result);
            }

            System.out.println("Client disconnected.");
            clientSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String calculate(String expr) {
        try {
            String[] parts = expr.split(" ");

            if (parts.length != 3)
                return "Error: Invalid expression";

            double num1 = Double.parseDouble(parts[0]);
            String op = parts[1];
            double num2 = Double.parseDouble(parts[2]);

            switch (op) {
                case "+":
                    return String.valueOf(num1 + num2);
                case "-":
                    return String.valueOf(num1 - num2);
                case "*":
                    return String.valueOf(num1 * num2);
                case "/":
                    if (num2 == 0)
                        return "Error: Division by zero";
                    return String.valueOf(num1 / num2);
                default:
                    return "Error: Invalid expression";
            }

        } 
        catch (Exception e) {
            return "Error: Invalid expression";
            
        }
        
    }
}
