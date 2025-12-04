package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Zomato {
    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.zomato.com/");

        // Wait for page to render completely
        Thread.sleep(3000);

        TakesScreenshot tks = (TakesScreenshot) driver;
        File src = tks.getScreenshotAs(OutputType.FILE);

        File dest = new File("C:\\Users\\dharm\\eclipse-workspace\\A11BasicSelenium\\src\\test\\java\\TakeScreenShot\\webpage2.png");
        // Ensure folder exists

        FileHandler.copy(src, dest);

        System.out.println("Screenshot taken successfully.");

        driver.quit();
    }
}
