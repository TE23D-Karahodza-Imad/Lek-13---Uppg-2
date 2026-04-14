// Klassen User representerar en användare från servern
// JSON-fält: id, user_name, email
public class User {
    private int id;
    private String user_name;   // användarnamn på forumet
    private String email;       // användarens e-post

    // Getters
    public int getId() { return id; }
    public String getUser_name() { return user_name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "User #" + id + " - " + user_name + " (" + email + ")";
    }
}
