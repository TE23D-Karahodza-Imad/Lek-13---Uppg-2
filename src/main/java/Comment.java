// Klassen Comment representerar en kommentar på ett forum-inlägg
// JSON-fält: postId, id, name, email, body, user_id
public class Comment {
    private int postId;     // id på posten som kommentaren tillhör
    private int id;         // kommentarens egna id
    private String name;    // kommentarens namn/titel
    private String email;   // författarens email
    private String body;    // texten i kommentaren
    private int user_id;    // användar-id (skolserverns variant)

    // Getters
    public int getPostId() { return postId; }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getBody() { return body; }
    public int getUser_id() { return user_id; }

    @Override
    public String toString() {
        return "Comment #" + id + " på post " + postId + " (av " + email + "): " + name;
    }
}
