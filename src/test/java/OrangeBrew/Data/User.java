package OrangeBrew.Data;

import java.util.UUID;

public class User {
    private String name;
    private String email;
    private String password;
    private String passwordConfirm;


    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", passwordConfirm='" + passwordConfirm + '\'' +
                '}';
    }

    public User getUser(){
        this.password = UUID.randomUUID().toString();
        this.passwordConfirm = this.password;
        return this;
    }

    public User withName(String name){
        this.name = name;
        return this;
    }
    public User withEmail(String email){
        this.email = email;
        return this;
    }
    public User withPassword(String password){
        this.password = password;
        this.passwordConfirm = password;
        return this;
    }
    public User withWrongPasswordConfirm(){
        this.passwordConfirm = UUID.randomUUID().toString();
        return this;
    }




    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPasswordConfirm() {
        return passwordConfirm;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPasswordConfirm(String passwordConfirm) {
        this.passwordConfirm = passwordConfirm;
    }
}
