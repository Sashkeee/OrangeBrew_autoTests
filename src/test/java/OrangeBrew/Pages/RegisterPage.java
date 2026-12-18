package OrangeBrew.Pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class RegisterPage {

        public SelenideElement setNewUserName(String newUserName) {
            return Selenide.$("#register-username").setValue(newUserName);
        }
        public SelenideElement setNewPassword(String newPassword) {
            return Selenide.$("#register-password").setValue(newPassword);
        }
        public SelenideElement setNewEmail(String newEmail) {
            return Selenide.$("#register-email").setValue(newEmail);
        }
        public SelenideElement setNewPasswordConfirmation(String newPasswordConfirmation) {
            return Selenide.$("#register-confirm-password").setValue(newPasswordConfirmation);
        }
        public SelenideElement setCheckBox (){
            return Selenide.$("form input[type=\"checkbox\"]").setSelected(true);
        }
        public void clickLoginButton(){
            Selenide.$("a[href=\"/login\"]").click();
        }
        public SelenideElement userNameErrorShows(){
            return Selenide.$(".auth-error[role='alert']").shouldBe(Condition.visible)
                    .shouldHave(Condition.exactTextCaseSensitive("Username already taken"));
        }
        public SelenideElement emailErrorShows(){
        return Selenide.$(".auth-error[role='alert']").shouldBe(Condition.visible)
                .shouldHave(Condition.exactTextCaseSensitive("Email already registered"));
    }
        public SelenideElement InvalidUserNameErrorShows(){
            return Selenide.$("#register-username:invalid").shouldBe(Condition.visible);
        }
        public SelenideElement InvalidUserNameErrorShows1(){
        return Selenide.$(".auth-error[role='alert']").shouldBe(Condition.visible).shouldHave(Condition.exactTextCaseSensitive("Логин должен содержать 3–32 символа и начинаться с латинской буквы. Допустимы только буквы A–Z, a–z и цифры 0–9."));
    }
        public void clickRegisterButton(){
            Selenide.$("form button[type='submit']").click();
        }




}
