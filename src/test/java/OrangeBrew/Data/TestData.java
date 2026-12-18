package OrangeBrew.Data;

import java.util.List;

public class TestData {
    public String validUsername = "testUser";
    public String shortUserName = "te";
    public String password = "testPassword";
    public String invalidUsername = "invalidUser";
    public String validPassword = "crm4lolz";
    public String invalidPassword = "invalidPassword";
    public String recipeName = "testRecipe";
    public String styleName = "Тестовый IPA";
    public int waterValue = 60;
    public int boilingTime = 60;
    public String validEmail = "testEmail@mail.ru";


    //------------------URL СТРАНИЦ-------------------------------
    public String loginPageURL = "http://localhost:8081/login";
    public String homePageURL = "http://localhost:8081/";
    public String loginPageAPI = "http://localhost:8081/api/auth/login";
    public String loginURI = "http://localhost:8081";
    public String registerPageURL = "http://localhost:8081/register";

    //------------------INGREDIENTS-------------------------------
    public List<String> recipeStyles = List.of(
            "IPA",
            "Pale Ale",
            "Stout",
            "Porter",
            "Lager",
            "Weissbier",
            "Saison",
            "Gose",
            "Sour Ale",
            "Barleywine"
    );
    public List<String> recipeNames = List.of(
            "Классический IPA (хмель Citra и Cascade)",
            "Тёмный стаут с кофейными нотами",
            "Пшеничное пиво (Weissbier) с кориандром",
            "Кислый эль (Sour Ale) с малиной",
            "Янтарный эль с карамельным солодом",
            "Портер с шоколадным солодом",
            "Лагер низового брожения (традиционный)",
            "Гозе с солью и лаймом",
            "Барливайн с выдержкой в бочке",
            "Сазон с пряными дрожжами"
    );
    public List<String> recipeNotes = List.of(
            "Для IPA добавь хмель Citra на сухое охмеление — даст яркий цитрусовый аромат.",
            "В стауте используй шоколадный и жжёный солод — получатся кофейно-шоколадные ноты.",
            "Пшеничное пиво: кориандр и цедра апельсина раскрывают пряно-цитрусовый профиль.",
            "Кислый эль: лактобактерии или фрукты дают нужную кислотность и аромат.",
            "Янтарный эль: карамельный солод придаёт цвет и сладковатую глубину вкуса.",
            "Портер: тёмный солод и немного какао — мягкий шоколадный оттенок без горечи.",
            "Лагер: низовое брожение при низкой температуре даёт чистый, свежий вкус.",
            "Гозе: щепотка соли и сок лайма создают освежающую солоновато-кислую палитру.",
            "Барливайн: высокая начальная плотность и выдержка в бочке — богатый, сложный вкус.",
            "Сазон: пряные дрожжи и лёгкие специи — фирменная фруктово-пряная кислинка."
    );
    //------------------KAFKA-------------------------------
    public String topic = "orangebrew.test.aqa.messages.v1";


}

