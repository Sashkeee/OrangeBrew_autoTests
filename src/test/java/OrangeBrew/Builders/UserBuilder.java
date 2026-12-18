package OrangeBrew.Builders;

import OrangeBrew.Data.User;
import net.datafaker.Faker;

public class UserBuilder {
    public User user = new User();
    Faker faker = new Faker();

    public UserBuilder() {
        user.withName(faker.regexify("aqa[A-Za-z0-9]{12}"));
//        user.withName(faker.name().firstName());
        user.withEmail(faker.internet().emailAddress());
        user.withPassword(faker.regexify("[A-Za-z0-9]{12}"));
    }


    public User build() {
        return user;
    }

    public UserBuilder withName (String name) {
        this.user.setName(name);
        return this;
    }
    public UserBuilder withEmail (String email) {
        this.user.setEmail(email);
        return this;
    }
    public UserBuilder withPassword (String password) {
        this.user.setPassword(password);
        this.user.setPasswordConfirm(password);
        return this;
    }
    public UserBuilder withPasswordConfirm (String passwordConfirm) {
        this.user.setPasswordConfirm(passwordConfirm);
        return this;
    }
    static void main() {
    UserBuilder b = new UserBuilder();
    User user = b
            .withEmail("saj_666@mail.ru")
            .withPasswordConfirm("123456")
            .build();
        System.out.println(user);
    }
}
