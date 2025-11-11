package sri;

import java.io.*;
import java.net.*;
import java.sql.*;
import sri.Idea;
import sri.DBConnection;

public class IdeaServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server started on port 5000...");

            while (true) {
                Socket socket = serverSocket.accept();
                new ClientHandler(socket).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler extends Thread {
    private Socket socket;

    ClientHandler(Socket socket) { this.socket = socket; }

    public void run() {
        try (ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream())) {

            String action = (String) ois.readObject();

            if (action.equals("submit")) {
                Idea idea = (Idea) ois.readObject();
                String response = saveIdea(idea);
                oos.writeObject(response);
            } else if (action.equals("fetch")) {
                String ideas = fetchAllIdeas();
                oos.writeObject(ideas);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String saveIdea(Idea idea) {
        String sql = "INSERT INTO ideas (title, description, submitter, status) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idea.getTitle());
            ps.setString(2, idea.getDescription());
            ps.setString(3, idea.getSubmitter());
            ps.setString(4, idea.getStatus());
            ps.executeUpdate();
            return "Idea submitted successfully!";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Failed to submit idea.";
        }
    }

    private String fetchAllIdeas() {
        StringBuilder sb = new StringBuilder();
        String sql = "SELECT * FROM ideas";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                sb.append("Title: ").append(rs.getString("title"))
                  .append("\nDescription: ").append(rs.getString("description"))
                  .append("\nSubmitter: ").append(rs.getString("submitter"))
                  .append("\nStatus: ").append(rs.getString("status"))
                  .append("\n\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }
}
