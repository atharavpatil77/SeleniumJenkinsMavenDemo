package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://trytestingthis.netlify.app/");
        //Login Form Demo
        driver.findElement(By.id("uname")).sendKeys("test");
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));

        Thread.sleep(2000);
        driver.findElement(By.id("pwd")).sendKeys("test");
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));

        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@value='Login']")).click();

        driver.quit();
    }
}