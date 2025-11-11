package sri;

import java.io.*;
import java.net.*;


public class IdeaClient {
    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static String submitIdea(Idea idea) {
        try (Socket socket = new Socket(HOST, PORT);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {

            oos.writeObject("submit");
            oos.writeObject(idea);

            return (String) ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error connecting to server.";
        }
    }

    public static String fetchAllIdeas() {
        try (Socket socket = new Socket(HOST, PORT);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {

            oos.writeObject("fetch");

            return (String) ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error connecting to server.";
        }
    }
}
