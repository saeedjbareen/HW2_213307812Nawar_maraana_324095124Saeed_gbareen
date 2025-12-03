package homework2;

import java.net.*;
import java.util.Scanner;

public class QuoteUDPClient {

    public static void main(String[] args) {

        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");

            Scanner scanner = new Scanner(System.in);

            while (true) {

                System.out.print("Enter GET for quote or exit to quit: ");
                String message = scanner.nextLine();

                byte[] sendBuffer = message.getBytes();

                // 1. יצירת חבילה לשרת
                DatagramPacket sendPacket =
                        new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, 8080);

                // 2. שליחת הבקשה לשרת
                clientSocket.send(sendPacket);

                if (message.equals("exit")) {
                    System.out.println("Client finished.");
                    break;
                }

                // 3. קבלת הציטוט מהשרת
                byte[] receiveBuffer = new byte[1024];
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);

                clientSocket.receive(receivePacket);

                String quote = new String(receivePacket.getData(), 0, receivePacket.getLength());

                // 4. הדפסת הציטוט
                System.out.println("Quote received: " + quote);
            }

            clientSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
