package praktikum.diplom3;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.diplom3.pom.MainPage;
import praktikum.diplom3.steps.Steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("UI. Part3")
@Feature("Раздел «Конструктор»")
public class ConstructorTabsTest extends BaseTest {
    private static final String BUNS_TAB = "Булки";
    private static final String SAUCES_TAB = "Соусы";
    private static final String FILLINGS_TAB = "Начинки";

    private MainPage mainPage;
    private Steps steps;

    @BeforeEach
    public void openConstructor() {
        mainPage = new MainPage();
        steps = new Steps(webDriver);

        steps.open(mainPage.getUrl())
                .waitForVisibility(mainPage.getActiveConstructorTab());
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Story("Переход к разделу «Булки»")
    @Description("Проверяем, что при открытии конструктора активна вкладка «Булки», "
            + "и после переключения на другую вкладку и обратно класс активной вкладки закрепляется за «Булками»")
    public void bunsTabTest() {
        // По умолчанию активна вкладка «Булки»
        assertActiveTab(BUNS_TAB);

        // Уходим на другую вкладку и возвращаемся
        steps.clickWhenClickable(mainPage.getConstructorTab(SAUCES_TAB));
        assertActiveTab(SAUCES_TAB);

        steps.clickWhenClickable(mainPage.getConstructorTab(BUNS_TAB));
        assertActiveTab(BUNS_TAB);
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Story("Переход к разделу «Соусы»")
    @Description("Проверяем, что при клике на вкладку «Соусы» класс активной вкладки закрепляется за ней")
    public void saucesTabTest() {
        steps.clickWhenClickable(mainPage.getConstructorTab(SAUCES_TAB));

        assertActiveTab(SAUCES_TAB);
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Story("Переход к разделу «Начинки»")
    @Description("Проверяем, что при клике на вкладку «Начинки» класс активной вкладки закрепляется за ней")
    public void fillingsTabTest() {
        steps.clickWhenClickable(mainPage.getConstructorTab(FILLINGS_TAB));

        assertActiveTab(FILLINGS_TAB);
    }

    private void assertActiveTab(String tabName) {
        // Класс tab_tab_type_current должен быть повешен на div нужной вкладки
        steps.waitForTextToBe(mainPage.getActiveConstructorTab(), tabName);
        assertEquals(tabName, steps.getText(mainPage.getActiveConstructorTab()),
                "Активной должна быть вкладка «" + tabName + "»");
    }
}
