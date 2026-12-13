package praktikum.diplom3.pom;

import org.openqa.selenium.By;

public class ForgotPasswordPage {

    // Страница восстановления пароля
    private final String url = "https://qa-stellarburgers.education-services.ru/forgot-password";

    //Заголовок "Восстановление пароля"
    private final By forgotPasswordHeading = By.xpath("//h2[normalize-space()='Восстановление пароля']");

    //Ссылка "Войти"
    private final By loginLink = By.xpath("//a[normalize-space()='Войти']");

    public String getUrl() {
        return url;
    }

    public By getForgotPasswordHeading() {
        return forgotPasswordHeading;
    }

    public By getLoginLink() {
        return loginLink;
    }
}
