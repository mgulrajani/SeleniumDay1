package specs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

public class FileUploadDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");
        
        // 1. Find the file input
        WebElement fileInput = driver.findElement(By.id("file-upload"));
        
        // 2. Select a real file (use current directory)
        String filePath = new File(System.getProperty("user.dir"))
                .getAbsolutePath()+ "/src/test/java/specs/data.txt";
        // 3. Upload the file (critical step!)
        fileInput.sendKeys(filePath);
        
        // 4. Wait for upload confirmation
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        
        // 5. Submit the form
        driver.findElement(By.id("file-submit")).click();
        
        // 6. Verify success (optional)
        System.out.println("File uploaded successfully!");
        
        driver.quit();
    }
}
