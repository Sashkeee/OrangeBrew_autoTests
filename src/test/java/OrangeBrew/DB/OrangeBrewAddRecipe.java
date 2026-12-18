package OrangeBrew.DB;

import org.jdbi.v3.core.Jdbi;

public class OrangeBrewAddRecipe {
    private static final String JDBC_URL =
            "jdbc:sqlite:C:/Users/user/Documents/ChatGPT/Обучение AQA JAVA/orangebrew-jdbi-practice.db?foreign_keys=on";

    private final Jdbi jdbi = Jdbi.create(JDBC_URL);

    public int addRecipeForUser(String username, String recipeName, String style) {
        return jdbi.withHandle(handle -> {
            var insert = handle.createUpdate("""
                    INSERT INTO recipes (name, style, user_id)
                    SELECT :recipeName, :style, u.id
                    FROM users AS u
                    WHERE u.username = :username
                    """);

            insert.bind("recipeName", recipeName);
            insert.bind("style", style);
            insert.bind("username", username);

            return insert.execute();
        });
    }

    public static void main(String[] args) {
        String username = "aqa_anna";
        String recipeName = "Orange Pale Ale";
        String style = "American Pale Ale";

        OrangeBrewAddRecipe db = new OrangeBrewAddRecipe();
        int insertedRows = db.addRecipeForUser(username, recipeName, style);

        if (insertedRows == 1) {
            System.out.println("Добавлен рецепт " + recipeName + " для " + username);
        } else {
            System.out.println("Пользователь " + username + " не найден.");
        }
    }
}