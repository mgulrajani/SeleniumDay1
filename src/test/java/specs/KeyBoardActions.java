package specs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();

/*

sendKeys

        driver.get("https://google.com");

        driver.findElement(By.name("q")).sendKeys("hello"+ Keys.ENTER);
 */


        //keyDown()
/*
        driver.get("https://google.com");

        driver.findElement(By.name("q")).sendKeys("hello"+ Keys.ENTER);

        Actions actionProvider= new Actions(driver);
        Action keyDown = actionProvider.keyDown(Keys.CONTROL).sendKeys("a").build();
        keyDown.perform();


        Thread.sleep(2000);
        driver.quit();
*/

        //keyUp


        Actions actionProvider= new Actions(driver);
        Action keyDown = actionProvider.keyDown(Keys.CONTROL).sendKeys("a").build();
        keyDown.perform();



    }

}
