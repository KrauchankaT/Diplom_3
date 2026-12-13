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
@Feature("Выход из аккаунта")
public class LogoutTest extends BaseTest {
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
    public void createUser() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        personalAccountPage = new PersonalAccountPage();
        userApiClient = new UserApiClient();
        steps = new Steps(webDriver);

        email = "logout_" + System.nanoTime() + "@example.com";
        accessToken = userApiClient.createUser(NAME, email, PASSWORD);
    }

    @AfterEach
    public void deleteUser() {
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке «Выйти» в личном кабинете")
    @Story("Выход по кнопке «Выйти» в личном кабинете")
    @Description("Проверяем, что авторизованный пользователь может выйти из аккаунта через личный кабинет "
            + "и после выхода попадает на страницу входа")
    public void logoutFromPersonalAccountTest() {
        steps.open(loginPage.getUrl())
                .waitForVisibility(loginPage.getLoginHeading())
                .enterText(loginPage.getEmailInput(), email)
                .enterText(loginPage.getPasswordInput(), PASSWORD)
                .clickWhenClickable(loginPage.getSubmitLoginButton())
                .waitForUrlToBe(mainPage.getUrl())
                .clickWhenClickable(mainPage.getPersonalAccountButton())
                .waitForVisibility(personalAccountPage.getLogoutButton())
                .clickWhenClickable(personalAccountPage.getLogoutButton())
                .waitForUrlToBe(loginPage.getUrl());

        assertEquals(loginPage.getUrl(), steps.getCurrentUrl(),
                "После выхода должен произойти переход на страницу входа");
    }
}
