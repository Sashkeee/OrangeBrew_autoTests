package OrangeBrew.DB;

import java.util.List;
import org.jdbi.v3.core.Jdbi;

public class OrangeBrewRecipesDb {
    private static final String JDBC_URL =
            "jdbc:sqlite:C:/Users/user/Documents/ChatGPT/Обучение AQA JAVA/orangebrew-jdbi-practice.db?foreign_keys=on";

    private final Jdbi jdbi = Jdbi.create(JDBC_URL);

    public record Recipe(long id, String name, String style) {}
    public record User(String id, String name) {}
// --------------Достать все рецепты Юзера username--------------
    public List<Recipe> findRecipesByUsername(String username) {
        return jdbi.withHandle(handle -> {
            var query = handle.createQuery("""
                    SELECT r.id, r.name, r.style
                    FROM recipes AS r
                    JOIN users AS u ON u.id = r.user_id
                    WHERE u.username = :username
                    ORDER BY r.id
                    """);

            query.bind("username", username);

            var mapped = query.map((row, context) -> new Recipe(
                    row.getLong("id"),
                    row.getString("name"),
                    row.getString("style")
            ));

            return mapped.list();
        });
    }
//--------------Достать всех юзеров______________________________
    public List<User> getAllUsers() {
        return jdbi.withHandle (handle ->  {
            var query = handle.createQuery("""
                    Select * from users
            """);
            var mapped = query.map((row, context) -> new User(
                    row.getString("id"),
                    row.getString("username"))
            );
            return mapped.list();
        });
    }

    public static void main(String[] args) {
        OrangeBrewRecipesDb db = new OrangeBrewRecipesDb();
        List<User> users = db.getAllUsers();
        for (User user : users) {
            List<Recipe> recipes = db.findRecipesByUsername(user.name);
            System.out.println("Рецепты пользователя " + user.name + ":");
            if (recipes.isEmpty()) {
                System.out.println("Рецептов нет");}
            else {
            for (Recipe recipe : recipes) {
                    System.out.println(recipe.id + " " + recipe.name);
            }
        }


    }
}}