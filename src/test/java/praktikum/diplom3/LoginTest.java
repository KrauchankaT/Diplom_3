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
import praktikum.diplom3.pom.ForgotPasswordPage;
import praktikum.diplom3.pom.LoginPage;
import praktikum.diplom3.pom.MainPage;
import praktikum.diplom3.pom.RegistrationPage;
import praktikum.diplom3.steps.Steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("UI. Part3")
@Feature("Вход в аккаунт")
public class LoginTest extends BaseTest {
    private static final String NAME = "Иван";
    private static final String PASSWORD = "password123";

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private ForgotPasswordPage forgotPasswordPage;
    private UserApiClient userApiClient;
    private Steps steps;
    private String email;
    private String accessToken;

    @BeforeEach
    public void createUser() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        forgotPasswordPage = new ForgotPasswordPage();
        userApiClient = new UserApiClient();
        steps = new Steps(webDriver);

        email = "login_" + System.nanoTime() + "@example.com";
        accessToken = userApiClient.createUser(NAME, email, PASSWORD);
    }

    @AfterEach
    public void deleteUser() {
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной странице")
    @Story("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Проверяем, что по кнопке «Войти в аккаунт» на главной странице открывается форма входа "
            + "и существующий пользователь может авторизоваться")
    public void loginFromMainPageTest() {
        steps.open(mainPage.getUrl())
                .clickWhenClickable(mainPage.getLoginButton())
                .waitForVisibility(loginPage.getLoginHeading());

        loginAndCheckRedirectToMainPage();
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Story("Вход через кнопку «Личный кабинет»")
    @Description("Проверяем, что неавторизованный пользователь при клике на «Личный кабинет» попадает "
            + "на форму входа и может авторизоваться")
    public void loginFromPersonalAccountTest() {
        steps.open(mainPage.getUrl())
                .clickWhenClickable(mainPage.getPersonalAccountButton())
                .waitForVisibility(loginPage.getLoginHeading());

        loginAndCheckRedirectToMainPage();
    }

    @Test
    @DisplayName("Вход через кнопку «Войти» в форме регистрации")
    @Story("Вход через кнопку в форме регистрации")
    @Description("Проверяем, что со страницы регистрации по ссылке «Войти» открывается форма входа "
            + "и пользователь может авторизоваться")
    public void loginFromRegistrationPageTest() {
        steps.open(registrationPage.getUrl())
                .waitForVisibility(registrationPage.getRegistrationHeading())
                .clickWhenClickable(registrationPage.getLoginLink())
                .waitForVisibility(loginPage.getLoginHeading());

        loginAndCheckRedirectToMainPage();
    }

    @Test
    @DisplayName("Вход через кнопку «Войти» в форме восстановления пароля")
    @Story("Вход через кнопку в форме восстановления пароля")
    @Description("Проверяем, что со страницы восстановления пароля по ссылке «Войти» открывается форма входа "
            + "и пользователь может авторизоваться")
    public void loginFromForgotPasswordPageTest() {
        steps.open(loginPage.getUrl())
                .waitForVisibility(loginPage.getLoginHeading())
                .clickWhenClickable(loginPage.getForgotPasswordLink())
                .waitForVisibility(forgotPasswordPage.getForgotPasswordHeading())
                .clickWhenClickable(forgotPasswordPage.getLoginLink())
                .waitForVisibility(loginPage.getLoginHeading());

        loginAndCheckRedirectToMainPage();
    }

    private void loginAndCheckRedirectToMainPage() {
        steps.enterText(loginPage.getEmailInput(), email)
                .enterText(loginPage.getPasswordInput(), PASSWORD)
                .clickWhenClickable(loginPage.getSubmitLoginButton())
                .waitForUrlToBe(mainPage.getUrl());

        assertEquals(mainPage.getUrl(), steps.getCurrentUrl(),
                "После входа пользователь должен попасть на главную страницу");
    }
}
