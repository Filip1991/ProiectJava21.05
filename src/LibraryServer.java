import java.net.ServerSocket;
import java.net.Socket;

public class LibraryServer {

    public void start() {

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            System.out.println("Server pornit...");

            while (true) {

                Socket socket = serverSocket.accept();

                ClientHandler handler =
                        new ClientHandler(socket);

                new Thread(handler).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}