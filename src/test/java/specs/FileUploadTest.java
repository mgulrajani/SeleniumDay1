package specs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class FileUploadTest {
    public static void main(String[] args) {
       // ChromeOptions options = new ChromeOptions();
        //options.addArguments("headless");
        WebDriver driver = new ChromeDriver();

        // 1. Go to file upload page
        driver.get("https://demoqa.com/file-upload");

        // 2. WAIT for upload button
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.presenceOfElementLocated(By.id("input-file")));


        // 3. Upload file (real path)
        driver.findElement(By.id("input-file")).sendKeys("/muskaangulrajani/Desktop/Lab.doc");

        // 4. Verify upload (explicit wait for confirmation)
        WebDriverWait wait = new WebDriverWait(driver ,Duration.ofSeconds(5));

    wait.until(ExpectedConditions.presenceOfElementLocated(By.id("file-upload-success")));
        System.out.println("File uploaded successfully!");

        // 5. Close browser
        driver.quit();
    }
}
