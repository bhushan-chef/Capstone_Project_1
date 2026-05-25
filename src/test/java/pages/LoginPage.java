package pages;

import org.openqa.selenium.By;
import utils.ConfigReader;

public class LoginPage extends BasePage {

    private final By emailInput =
            By.cssSelector("[data-testid='login-email']");

    private final By passwordInput =
            By.id("password");

    private final By loginButton =
            By.xpath("//button[contains(text(),'Login')]");

    private final By dashboardText =
            By.xpath("//*[contains(text(),'My Notes')]");

    public void openApplication() {

        driver.get(
                ConfigReader.getProperty("baseUrl") + "/login"
        );
    }

    public void login(String email, String password) {

        type(emailInput, email);

        type(passwordInput, password);

        click(loginButton);
    }

    public boolean isDashboardDisplayed() {

        return isDisplayed(dashboardText);
    }
}