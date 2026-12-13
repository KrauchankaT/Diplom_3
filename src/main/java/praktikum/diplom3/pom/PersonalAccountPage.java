package praktikum.diplom3.pom;

import org.openqa.selenium.By;

public class PersonalAccountPage {

    // Личный кабинет: /account редиректит на /account/profile
    private final String url = "https://qa-stellarburgers.education-services.ru/account/profile";

    //Кнопка "Выход" (в задании — «Выйти»)
    private final By logoutButton = By.xpath("//button[normalize-space()='Выход']");

    public String getUrl() {
        return url;
    }

    public By getLogoutButton() {
        return logoutButton;
    }
}
