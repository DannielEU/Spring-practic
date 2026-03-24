package or.edu.escuelaing.daniel.Server;

import java.net.*;
import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {
    Resolver resolver;
    public HttpServer() throws IOException {

        this.resolver = new Resolver();

        ExecutorService pool = Executors.newFixedThreadPool(10);
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(36000);
        } catch (IOException e) {
            System.err.println("Could not listen on port: 36000.");

            System.exit(1);
        }
        Socket clientSocket = null;
        try {
            System.out.println("Listo para recibir ...");

            boolean fordware = true;
            while(fordware) {
                clientSocket = serverSocket.accept();
                Socket finalClientSocket = clientSocket;
                pool.execute(()-> {
                    try {
                        conexion(finalClientSocket);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
            }
        } catch (IOException e) {
            System.err.println("Accept failed.");
            System.exit(1);
        }

    }

    private void conexion(Socket clientSocket) throws IOException {
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        String path = in.readLine().split(" ")[1];
        while (in.ready()) in.readLine();

        int status;
        String statusText;
        String body;
        String contentType = "application/json";

        try {
            body = resolver.invoker(path);
            status = 200;
            statusText = "OK";
            
            // Detectar si es la ruta /cliente para servir HTML
            String cleanPath = path.split("\\?")[0];
            if (cleanPath.equals("/cliente")) {
                contentType = "text/html;charset=UTF-8";
            }
        } catch (IllegalArgumentException e) {
            status = 404;
            statusText = "Not Found";
            body = "{\"error\": \"" + e.getMessage() + "\"}";
        } catch (ClassNotFoundException e) {
            status = 404;
            statusText = "Not Found";
            body = "{\"error\": \"Clase no encontrada: " + e.getMessage() + "\"}";
        } catch (Exception e) {
            status = 500;
            statusText = "Internal Server Error";
            body = "{\"error\": \"" + e.getMessage() + "\"}";
        }

        String outputLine = "HTTP/1.1 " + status + " " + statusText + "\r\n"
                + "Content-Type: " + contentType + "\r\n"
                + "\r\n"
                + body;
        out.println(outputLine);
        out.close();
        in.close();
        clientSocket.close();
    }
}
