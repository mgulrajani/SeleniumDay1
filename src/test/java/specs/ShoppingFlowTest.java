package specs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

public class ShoppingFlowTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://trytestingthis.netlify.app/");
    }

    @Test
    public void shoppingFlow() {
        LoginPage login = new LoginPage(driver);
        login.login("test","test");

        ProductPage product = new ProductPage(driver);
        product.selectProduct("Option 2");
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.checkout();

        Assert.assertTrue(driver.getPageSource().contains("Order placed"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
