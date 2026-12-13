package praktikum.diplom3.pom;

import org.openqa.selenium.By;

public class LoginPage {

    // Страница входа
    private final String url = "https://qa-stellarburgers.education-services.ru/login";

    //Заголовок "Вход"
    private final By loginHeading = By.xpath("//h2[text()='Вход']");

    //Поле "email"
    private final By emailInput = By.xpath("//label[text()='Email']/parent::div/input");

    //Поле "Пароль"
    private final By passwordInput = By.xpath("//label[text()='Пароль']/parent::div/input");

    //Кнопка "Войти"
    private final By submitLoginButton = By.xpath("//button[normalize-space()='Войти']");

    //Ссылка "Зарегистрироваться"
    private final By registerLink = By.xpath("//a[normalize-space()='Зарегистрироваться']");

    //Ссылка "Восстановить пароль"
    private final By forgotPasswordLink = By.xpath("//a[normalize-space()='Восстановить пароль']");

    public String getUrl() {
        return url;
    }

    public By getLoginHeading() {
        return loginHeading;
    }

    public By getEmailInput() {
        return emailInput;
    }

    public By getPasswordInput() {
        return passwordInput;
    }

    public By getSubmitLoginButton() {
        return submitLoginButton;
    }

    public By getRegisterLink() {
        return registerLink;
    }

    public By getForgotPasswordLink() {
        return forgotPasswordLink;
    }
}
