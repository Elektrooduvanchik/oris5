package sockets.chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket serverSocket;

    public Server(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public void startServer() {
        try {
            while (!serverSocket.isClosed()) {
                Socket socket = serverSocket.accept();
                System.out.println("New client");
                try {
                    ClientHandler clientHandler = new ClientHandler(socket);
                    Thread thread = new Thread(clientHandler);
                    thread.start();
                }
                catch (IllegalArgumentException illegalStateException) {
                    try {
                        socket.close();
                    }
                    catch (IOException closeIOException) {
                        throw new IllegalStateException("Ошибка при закрытии сокета: " + closeIOException);
                    }
                }
            }
        }
        catch (IOException e) {
            throw new IllegalStateException("Ошибка ввода/вывода: " + e);
        }
    }

    public void closeServerSocket() {
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка при закрытии серверного сокета: " + e);
        }
    }

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1235);
        Server server = new Server(serverSocket);
        server.startServer();
    }
}
