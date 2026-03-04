import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {
    private static final int SERVER_PORT = 12345;
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(SERVER_PORT);
            System.out.println("Servidor de calculadora UDP"+ SERVER_PORT);

            while (true) {
                // Prepararbuffer y datagarma para recibir el mensaje del cliente
                byte[] receiveData = new byte[1024];
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                socket.receive(receivePacket);
                // Convertir los bytes recibidos a un String y dividirlo por ":"
                String request = new String(receivePacket.getData(), 0, receivePacket.getLength());
                String[] parts = request.split(":");
                // Dividir y asignar la operacion y los 2 numeros.
                String operation = parts[0];
                int numero1 = Integer.parseInt(parts[1]);
                int numero2 = Integer.parseInt(parts[2]);
                int result = 0;
                // Filtrar por operacion
                if (operation.equals("SUMA")){
                    result = numero1 + numero2;
                } else if (operation.equals("RESTA")) {
                    result = numero1 - numero2;
                } else if (operation.equals("MULT")){
                    result = numero1 * numero2;
                } else if (operation.equals("DIV")) {
                    result = numero1 / numero2;
                }
                // Construir la respuesta y enviarla al cliente
                String response = "Resultado: " +result;
                    // paqueteUDP(bytesDeLaREspuesta, longitudDeLaREspuesta, IpDelCliente, PuertoDelCliente)
                DatagramPacket packetToSend = new DatagramPacket(response.getBytes(), response.getBytes().length,
                        receivePacket.getAddress(), receivePacket.getPort());
                socket.send(packetToSend);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}