package KafkaTests;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.mapper.reflect.ConstructorMapper;

public class NotificationDb {
    String jdbcUrl = "jdbc:sqlite:C:/Users/user/Documents/ChatGPT/OrangeBrew/.local/aqa-data/notifications.db";

    public Jdbi createJdbi() {
        return Jdbi.create(jdbcUrl);

    }
    public int countNotifications(){
        Jdbi jdbi = createJdbi();
        return jdbi.withHandle(handle -> {
            var query = handle.createQuery("SELECT COUNT(*) FROM notifications");
            var mapped = query.mapTo(Integer.class);
            return mapped.one();
    });
    }

    public NotificationRow getNotificationByEventId(String eventId) {
        Jdbi jdbi = createJdbi();
        return jdbi.withHandle(handle -> {
            var query = handle.createQuery("SELECT event_id, user_id, type, message, processed_at FROM notifications WHERE event_id = :eventId");
            query.bind("eventId", eventId);
            var mapped = query.map(ConstructorMapper.of(NotificationRow.class));
            return mapped.one();
        });

    }
    public int countNotifications(String eventId){
        Jdbi jdbi = createJdbi();
        return jdbi.withHandle(handle -> {
            var query = handle.createQuery("SELECT COUNT(*) FROM notifications WHERE event_id = :eventId");
            query.bind("eventId", eventId);
            var mapped = query.mapTo(Integer.class);
            return mapped.one();
        });
    }

    static void main() {
        NotificationDb notificationDb = new NotificationDb();
        notificationDb.countNotifications("вмвмвмвм");
        System.out.println("Notifications count: " + notificationDb.countNotifications());
    }
}
