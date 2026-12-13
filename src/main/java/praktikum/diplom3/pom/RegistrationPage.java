package praktikum.diplom3.pom;

import org.openqa.selenium.By;

public class RegistrationPage {

    // Страница регистрации
    private final String url = "https://qa-stellarburgers.education-services.ru/register";

    //Заголовок "Регистрация"
    private final By registrationHeading = By.xpath("//h2[normalize-space()='Регистрация']");

    //Поле "Имя"
    private final By nameInput = By.xpath("//label[text()='Имя']/parent::div/input");

    //Поле "Email"
    private final By emailInput = By.xpath("//label[text()='Email']/parent::div/input");

    //Поле "Пароль"
    private final By passwordInput = By.xpath("//label[text()='Пароль']/parent::div/input");

    //Кнопка "Зарегистрироваться"
    private final By registerButton = By.xpath("//button[normalize-space()='Зарегистрироваться']");

    //Ссылка "Войти"
    private final By loginLink = By.xpath("//a[normalize-space()='Войти']");

    //Сообщение об ошибке
    private final By errorMessage = By.xpath("//p[contains(@class, 'input__error')]");

    public String getUrl() {
        return url;
    }

    public By getRegistrationHeading() {
        return registrationHeading;
    }

    public By getNameInput() {
        return nameInput;
    }

    public By getEmailInput() {
        return emailInput;
    }

    public By getPasswordInput() {
        return passwordInput;
    }

    public By getRegisterButton() {
        return registerButton;
    }

    public By getLoginLink() {
        return loginLink;
    }

    public By getErrorMessage() {
        return errorMessage;
    }
}
