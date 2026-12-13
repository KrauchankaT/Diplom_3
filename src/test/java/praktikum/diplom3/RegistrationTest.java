package praktikum.diplom3;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.diplom3.api.UserApiClient;
import praktikum.diplom3.pom.LoginPage;
import praktikum.diplom3.pom.MainPage;
import praktikum.diplom3.pom.RegistrationPage;
import praktikum.diplom3.steps.Steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("UI. Part3")
@Feature("Регистрация")
public class RegistrationTest extends BaseTest {
    private static final String NAME = "Иван";
    private static final String VALID_PASSWORD = "password123";
    private static final String SHORT_PASSWORD = "12345";

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private UserApiClient userApiClient;
    private Steps steps;
    private String email;

    @BeforeEach
    public void openRegistrationPage() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        userApiClient = new UserApiClient();
        steps = new Steps(webDriver);

        email = "test_" + System.nanoTime() + "@example.com";

        steps.open(mainPage.getUrl())
                .clickWhenClickable(mainPage.getLoginButton())
                .waitForVisibility(loginPage.getLoginHeading())
                .clickWhenClickable(loginPage.getRegisterLink())
                .waitForVisibility(registrationPage.getRegistrationHeading());
    }

    @AfterEach
    public void deleteUserIfCreated() {
        // Пользователь создаётся только в тесте успешной регистрации;
        // для теста с коротким паролем логин не пройдёт и удалять будет нечего
        userApiClient.deleteUserIfExists(email, VALID_PASSWORD);
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Story("Успешная регистрация нового пользователя")
    @Description("Проверяем, что новый пользователь успешно регистрируется и после регистрации открывается страница входа")
    public void successfulRegistrationTest() {
        steps.enterText(registrationPage.getNameInput(), NAME)
                .enterText(registrationPage.getEmailInput(), email)
                .enterText(registrationPage.getPasswordInput(), VALID_PASSWORD)
                .clickWhenClickable(registrationPage.getRegisterButton())
                .waitForUrlContains("/login");

        assertTrue(steps.getCurrentUrl().endsWith("/login"),
                "После успешной регистрации должен быть переход на страницу входа");
    }

    @Test
    @DisplayName("Ошибка при пароле короче шести символов")
    @Story("Ошибка для некорректного пароля")
    @Description("Проверяем, что при пароле короче шести символов отображается ошибка «Некорректный пароль» "
            + "и пользователь остаётся на странице регистрации")
    public void shortPasswordRegistrationTest() {
        steps.enterText(registrationPage.getNameInput(), NAME)
                .enterText(registrationPage.getEmailInput(), email)
                .enterText(registrationPage.getPasswordInput(), SHORT_PASSWORD)
                .clickWhenClickable(registrationPage.getRegisterButton());

        assertEquals("Некорректный пароль",
                steps.getText(registrationPage.getErrorMessage()),
                "Для пароля короче шести символов должна отображаться ошибка");
        assertTrue(steps.getCurrentUrl().endsWith("/register"),
                "При некорректном пароле пользователь должен остаться на странице регистрации");
    }
}
