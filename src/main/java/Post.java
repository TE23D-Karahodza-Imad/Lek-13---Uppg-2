// Klassen Post representerar ett forum-inlägg från servern
// JSON-fält: userId, id, title, body, user_id
public class Post {
    private int userId;     // id på användaren som skapade posten
    private int id;         // postens egna id
    private String title;   // titeln på posten
    private String body;    // innehållet i posten
    private int user_id;    // användar-id (skolserverns variant)

    // Getters
    public int getUserId() { return userId; }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public int getUser_id() { return user_id; }

    @Override
    public String toString() {
        return "Post #" + id + " (av user " + userId + "): " + title;
    }
}
