import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.Scanner;

public class UDPClient {
    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try {
            //Crea un socket UDP i convierte la ip en un objeto (datagram solo acepta InetAddress)
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName(SERVER_IP);
            Scanner scanner = new Scanner(System.in);
            while(true){
                // Pregunta al cliente la operación
                System.out.println("Operación(SUMA, RESTA, MULT, DIV o EXIT para salir): ");
                String operacion = scanner.nextLine().toUpperCase();
                // Filtra el exit
                if (operacion.equals("EXIT")){
                    System.out.println("Saliendo...");
                    break;
                }
                // Pregunta los numeros
                System.out.println("Primer numero:");
                int numero1 = Integer.parseInt(scanner.nextLine());
                System.out.println("Primer numero:");
                int numero2 = Integer.parseInt(scanner.nextLine());
                // Pasa las respuestas a una cadena de texto
                String mensaje = operacion+":"+numero1+":"+numero2;
                // Genera un array de bytes
                byte[] dataToSend = mensaje.getBytes();
                //Envia el mensaje a un servidor y puerto especificado
                DatagramPacket sendPacket = new DatagramPacket(dataToSend, dataToSend.length, serverAddress, SERVER_PORT);
                socket.send(sendPacket);
                //Preparamos la estructura para recibir el mensaje
                byte[] dataToRecive = new byte[1024];
                DatagramPacket receivePacket = new DatagramPacket(dataToRecive, dataToRecive.length);
                socket.receive(receivePacket);
                // Muestra el resultado por pantalla
                String result = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Respuesta del servidor: "+result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}