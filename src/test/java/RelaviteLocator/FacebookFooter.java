package RelaviteLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class FacebookFooter {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");


         driver.findElement(
            RelativeLocator.with(By.tagName("input")).above(By.name("pass"))
            )
            .sendKeys("saurabhnbd8@gmail.com");
         driver.findElement(
                 RelativeLocator.with(By.tagName("input")).above(By.name("login"))
                 )
                 .sendKeys("saurabh@88");
         driver.findElement(By.name("login")).click();
         Thread.sleep(3000);
        

     

      //  driver.quit();
    }
}
