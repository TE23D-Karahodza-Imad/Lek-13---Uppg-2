import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

// Uppgift lek 13 uppg 2: Users
// Bygger vidare på uppg 1 - lägger till användarinformation

public class App {

    static final String BASE_URL = "http://10.151.168.5:32768";

    public static void main(String[] args) {
        Gson gson = new Gson();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Forum Tråd med Användare ===");

        try {
            // Hämta all data från servern
            System.out.println("Hämtar data från servern...");
            List<Post> allaPoster = hämtaLista(gson, "/posts", Post.class);
            List<Comment> allaKommentarer = hämtaLista(gson, "/comments", Comment.class);
            List<User> allaAnvändare = hämtaLista(gson, "/users", User.class);

            System.out.println("Poster: " + allaPoster.size() +
                               ", Kommentarer: " + allaKommentarer.size() +
                               ", Användare: " + allaAnvändare.size());

            // Skapa en Map för snabb sökning av användare via id
            Map<Integer, User> användarMap = allaAnvändare.stream()
                .collect(Collectors.toMap(User::getId, u -> u));

            // Välj en post att visa
            System.out.print("\nAnge post-id (1-" + allaPoster.size() + "): ");
            int valtPostId = sc.nextInt();

            Post valdPost = allaPoster.stream()
                .filter(p -> p.getId() == valtPostId)
                .findFirst().orElse(null);

            if (valdPost == null) {
                System.out.println("Post hittades inte.");
                return;
            }

            // Hämta skaparen av posten
            User postSkapare = användarMap.get(valdPost.getUserId());

            // Filtrera kommentarer för denna post
            List<Comment> postKommentarer = allaKommentarer.stream()
                .filter(c -> c.getPostId() == valtPostId)
                .collect(Collectors.toList());

            // Del A: Skriv ut forumtråden med användarnamn
            System.out.println("\n========================================");
            System.out.println("FORUM TRÅD med ANVÄNDARE:");
            System.out.println("========================================");
            System.out.println("Post #" + valdPost.getId() + ": " + valdPost.getTitle());
            System.out.println("Skapad av: " +
                (postSkapare != null ? postSkapare.getUser_name() : "Okänd"));
            System.out.println("\nKommentarer:");

            for (Comment c : postKommentarer) {
                User kommentarSkapare = användarMap.get(c.getUser_id());
                System.out.println("  [" + c.getId() + "] " + c.getName());
                System.out.println("  Skriven av: " +
                    (kommentarSkapare != null ? kommentarSkapare.getUser_name() : c.getEmail()));
                System.out.println();
            }

            // Del A: Antal kommentarer per användare - alla kommentarer
            System.out.println("========================================");
            System.out.println("KOMMENTARSTATISTIK (alla kommentarer):");
            System.out.println("========================================");

            // Räkna kommentarer per user_id med streams
            Map<Integer, Long> kommentarerPerUser = allaKommentarer.stream()
                .collect(Collectors.groupingBy(Comment::getUser_id, Collectors.counting()));

            // Sortera efter antal kommentarer (högst först) och skriv ut
            kommentarerPerUser.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue())) // högst först
                .forEach(entry -> {
                    User u = användarMap.get(entry.getKey());
                    String användarnamn = (u != null) ? u.getUser_name() : "Användare #" + entry.getKey();
                    System.out.printf("  %-25s %d kommentarer%n", användarnamn, entry.getValue());
                });

        } catch (Exception e) {
            System.out.println("Fel: " + e.getMessage());
            System.out.println("Kontrollera att du är ansluten till skolnätverket.");
        } finally {
            Unirest.shutDown();
            sc.close();
        }
    }

    // Generisk metod för att hämta en lista av objekt från servern
    @SuppressWarnings("unchecked")
    public static <T> List<T> hämtaLista(Gson gson, String endpoint, Class<T> klass) {
        HttpResponse<String> svar = Unirest.get(BASE_URL + endpoint).asString();
        Type listTyp = TypeToken.getParameterized(ArrayList.class, klass).getType();
        return gson.fromJson(svar.getBody(), listTyp);
    }
}
