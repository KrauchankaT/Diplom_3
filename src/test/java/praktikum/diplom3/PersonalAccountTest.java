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
import praktikum.diplom3.pom.PersonalAccountPage;
import praktikum.diplom3.steps.Steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("UI. Part3")
@Feature("Личный кабинет")
public class PersonalAccountTest extends BaseTest {
    private static final String NAME = "Иван";
    private static final String PASSWORD = "password123";

    private MainPage mainPage;
    private LoginPage loginPage;
    private PersonalAccountPage personalAccountPage;
    private UserApiClient userApiClient;
    private Steps steps;
    private String email;
    private String accessToken;

    @BeforeEach
    public void createUserAndLogin() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        personalAccountPage = new PersonalAccountPage();
        userApiClient = new UserApiClient();
        steps = new Steps(webDriver);

        email = "account_" + System.nanoTime() + "@example.com";
        accessToken = userApiClient.createUser(NAME, email, PASSWORD);

        // Логинимся, чтобы личный кабинет был доступен
        steps.open(loginPage.getUrl())
                .waitForVisibility(loginPage.getLoginHeading())
                .enterText(loginPage.getEmailInput(), email)
                .enterText(loginPage.getPasswordInput(), PASSWORD)
                .clickWhenClickable(loginPage.getSubmitLoginButton())
                .waitForUrlToBe(mainPage.getUrl());
    }

    @AfterEach
    public void deleteUser() {
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет по кнопке «Личный кабинет»")
    @Story("Переход в личный кабинет")
    @Description("Проверяем, что авторизованный пользователь по клику на «Личный кабинет» "
            + "попадает на страницу личного кабинета")
    public void openPersonalAccountTest() {
        steps.clickWhenClickable(mainPage.getPersonalAccountButton())
                .waitForVisibility(personalAccountPage.getLogoutButton())
                .waitForUrlToBe(personalAccountPage.getUrl());

        assertEquals(personalAccountPage.getUrl(), steps.getCurrentUrl(),
                "По клику на «Личный кабинет» должен открываться личный кабинет");
    }
}
