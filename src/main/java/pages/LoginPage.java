package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    By uname = By.id("uname");
    By pwd = By.id("pwd");
    By loginBtn = By.xpath("//input[@value='Login']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        driver.findElement(uname).sendKeys(user);
        driver.findElement(pwd).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}
