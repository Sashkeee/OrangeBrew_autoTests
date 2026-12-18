package OrangeBrew.Pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class HomePage {
public void shouldBeOpened(String userName) {
    Selenide.$("[data-testid='header-username']").shouldBe(Condition.visible)
            .shouldHave(Condition.exactTextCaseSensitive(userName));
}
public void shouldNotBeOpened(String userName) {
        Selenide.$("data-testid=\"header-username\"").shouldNotBe(Condition.visible)
                .shouldNotHave(Condition.exactTextCaseSensitive(userName));
    }
public BrewingPage openBrewery(){
    Selenide.$("[href='/brewing'][aria-label='Перейти в раздел Пивоварение']").click();
    return new BrewingPage();
}






}
