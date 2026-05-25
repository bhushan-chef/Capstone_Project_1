package pages;

import drivers.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class BasePage {

    protected WebDriver driver;

    public BasePage() {

        this.driver = DriverFactory.getDriver();
    }

    protected void click(By locator) {

        WaitUtils.waitForElement(locator).click();
    }

    protected void type(By locator, String text) {

        WebElement element = WaitUtils.waitForElement(locator);

        element.clear();

        element.sendKeys(text);
    }

    protected String getText(By locator) {

        return WaitUtils.waitForElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {

        return WaitUtils.waitForElement(locator).isDisplayed();
    }
}