package specs;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class Browser {

    public static void main(String[] args) {
        WebDriver driver  = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://google.com");
        driver.navigate().to("https://selenium.dev");
        System.out.println(driver.getTitle());



         //Screenshots

        File srcFile =  ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile,new File("./image1.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}


