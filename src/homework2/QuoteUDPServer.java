package homework2;

import java.net.*;
import java.util.Random;

public class QuoteUDPServer {

    public static void main(String[] args) {

        // רשימת ציטוטים
        String[] quotes = {
                "The only limit is your mind.",
                "Success is not final, failure is not fatal.",
                "Dream big. Work hard.",
                "Stay hungry, stay foolish.",
                "Believe you can and you're halfway there.",
                "Nawar & Saeed — two minds, one vision.",
                "Together we build, together we grow — Nawar and Saeed."
        };

        Random rand = new Random();

        try {
            // 1. יצירת שרת המאזין בפורט 8080
            DatagramSocket serverSocket = new DatagramSocket(8080);
            System.out.println("Server is listening on port 8080...");

            byte[] receiveBuffer = new byte[1024];

            while (true) {

                // 2. קבלת חבילה מהלקוח
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                // הפיכת התוכן למחרוזת
                String clientMsg = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received request: " + clientMsg);

                if (clientMsg.equals("exit")) {
                    System.out.println("Server shutting down.");
                    break;
                }

                // 3. בחירת ציטוט אקראי
                String randomQuote = quotes[rand.nextInt(quotes.length)];

                // 4. שליחת ציטוט חזרה ללקוח
                byte[] sendBuffer = randomQuote.getBytes();

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                DatagramPacket sendPacket =
                        new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);

                serverSocket.send(sendPacket);
            }

            serverSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
