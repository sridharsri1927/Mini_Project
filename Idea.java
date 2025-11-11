package sri;

import java.io.Serializable;

public class Idea implements Serializable {
    private String title;
    private String description;
    private String submitter;
    private String status;

    public Idea(String title, String description, String submitter, String status) {
        this.title = title;
        this.description = description;
        this.submitter = submitter;
        this.status = status;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSubmitter() { return submitter; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Title: " + title + "\nDescription: " + description +
               "\nSubmitter: " + submitter + "\nStatus: " + status + "\n";
    }
}
