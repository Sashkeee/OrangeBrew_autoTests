package OrangeBrew.DB;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class OrangeBrewLiveUsers {
    public static long countUsers() throws IOException, InterruptedException {
        String script = """
                const Database = require('better-sqlite3');
                const db = new Database(process.env.DB_PATH, { readonly: true });

                try {
                    const row = db.prepare('SELECT COUNT(*) AS total FROM users')
                        .safeIntegers()
                        .get();
                    console.log(row.total.toString());
                } finally {
                    db.close();
                }
                """;

        Process process = new ProcessBuilder(
                "docker", "exec", "orangebrew-local-backend", "node", "-e", script
        )
                .redirectError(ProcessBuilder.Redirect.INHERIT)
                .start();

        String output;
        try (var stdout = process.getInputStream()) {
            output = new String(stdout.readAllBytes(), StandardCharsets.UTF_8).strip();
        }

        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new IOException("Команда docker exec завершилась с кодом " + exitCode);
        }

        return Long.parseLong(output);
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        long userCount = countUsers();
        System.out.println("Количество пользователей OrangeBrew: " + userCount);
    }
}