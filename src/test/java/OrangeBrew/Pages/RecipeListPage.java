package OrangeBrew.Pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class RecipeListPage {

    private final SelenideElement page = $(".brew-catalog.recipe-list");
    private final SelenideElement toolbar = page.$(".catalog-actions");

    // Заголовок и кнопки вверху страницы
    public final SelenideElement heading = page.$("header h1");
    public final SelenideElement backButton =
            page.$("button[aria-label='Назад к пивоварению']");
    public final SelenideElement libraryButton =
            toolbar.$("button[title='Библиотека публичных рецептов']");
    public final SelenideElement newRecipeButton =
            toolbar.$("button.catalog-primary");
    public final SelenideElement importJsonButton =
            toolbar.$("button[title='Импорт JSON']");
    public final SelenideElement exportJsonButton =
            toolbar.$("button[title='Экспорт JSON']");
    public final SelenideElement importXmlButton =
            toolbar.$("button[title='Импорт BeerXML']");
    public final SelenideElement exportAllXmlButton =
            toolbar.$("button[title='Экспорт всех рецептов в BeerXML']");

    // Состояния списка
    public final SelenideElement loading = page.$(".spin + span");
    public final SelenideElement loadError =
            page.$(":scope > .industrial-panel:has(> svg)");
    public final SelenideElement emptyMessage =
            page.$(":scope > .industrial-panel > p");
    public final SelenideElement createFirstButton =
            page.$$(":scope > .industrial-panel > button")
                    .findBy(exactTextCaseSensitive("Создать первый рецепт"));

    public final ElementsCollection cards = page.$$(".recipe-cards > .recipe-card");
    private final ElementsCollection titles = page.$$(".recipe-card-content > h3");

    public void shouldBeOpened() {
        heading.shouldBe(visible)
                .shouldHave(exactTextCaseSensitive("Выбор рецепта"));
    }

    private void waitForList() {
        shouldBeOpened();
        loading.should(disappear);
        loadError.shouldNot(exist);

        // После загрузки видна хотя бы одна карточка или надпись «Рецептов нет».
        page.$(".recipe-cards > .recipe-card, :scope > .industrial-panel > p")
                .shouldBe(visible);
    }

    public void findRecipe(String name) {
        titles.findBy(exactTextCaseSensitive(name)).shouldBe(visible);
    }

    public void shouldNotContainRecipe(String name) {
        waitForList();
        titles.filterBy(exactTextCaseSensitive(name)).shouldHave(size(0));
    }

    public RecipeCard card(String name) {
        ElementsCollection matches = titles.filterBy(exactTextCaseSensitive(name));
        matches.shouldHave(size(1));
        return new RecipeCard(matches.first().closest(".recipe-card"));
    }

    public void deleteRecipe(String name) {
        card(name).deleteButton.click();
        Selenide.confirm("Удалить рецепт?");
    }

    // Элементы одной конкретной карточки
    public static class RecipeCard {
        public final SelenideElement name, style, date, batchSize, mashSteps;
        public final SelenideElement detailsButton, exportXmlButton, editButton,
                deleteButton, selectButton;

        private RecipeCard(SelenideElement card) {
            SelenideElement content = card.$(".recipe-card-content");
            SelenideElement actions = card.$(".recipe-card-actions");

            name = content.$("h3");
            style = content.$("span.text-mono");
            date = content.$("span:has(svg.lucide-calendar)");
            batchSize = content.$$("span")
                    .findBy(matchText("^\\d+(?:[.,]\\d+)?\\s+л$"));
            mashSteps = content.$("span:has(svg.lucide-clock)");

            detailsButton = actions.$("button[aria-label='Детали рецепта']");
            exportXmlButton = actions.$("button[aria-label='Экспорт в BeerXML']");
            editButton = actions.$("button[aria-label='Редактировать рецепт']");
            deleteButton = actions.$("button[aria-label='Удалить рецепт']");
            selectButton = actions.$("button.recipe-select");
        }
    }

    // Окно «Импорт BeerXML»
    public final SelenideElement xmlDialog = page.$(".modal-content");
    public final SelenideElement xmlHeading = xmlDialog.$(".modal-header h2");
    public final SelenideElement xmlClose = xmlDialog.$("button[aria-label='Закрыть']");
    public final SelenideElement xmlDropZone = xmlDialog.$(".beerxml-dropzone");
    public final SelenideElement xmlFile = xmlDropZone.$("input[type='file']");
    public final SelenideElement xmlUploading = xmlDialog.$(".beerxml-uploading");
    public final SelenideElement xmlError = xmlDialog.$(".beerxml-result.error");
    public final SelenideElement xmlSuccess = xmlDialog.$(".beerxml-result.success");
    public final ElementsCollection xmlErrorItems = xmlError.$$("li");
    public final ElementsCollection xmlImportedRecipes = xmlSuccess.$$("li");
    public final SelenideElement xmlRetry = xmlDialog.$$(".modal-footer button")
            .findBy(exactTextCaseSensitive("Попробовать снова"));
    public final SelenideElement xmlCancel = xmlDialog.$$(".modal-footer button")
            .findBy(exactTextCaseSensitive("Отмена"));
    public final SelenideElement xmlDone = xmlDialog.$$(".modal-footer button")
            .findBy(exactTextCaseSensitive("Готово"));
}