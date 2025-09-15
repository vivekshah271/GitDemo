package Login;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Add_Information {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://hztl-apptitude-portal-qa.hi.zone/en/user/exampage");
        List<WebElement> dropdown = new ArrayList<WebElement>();
        dropdown = driver.findElements(By.className("dropdown-header"));
        Thread.sleep(3000);
        dropdown.get(0).click();
        dropdown.get(0).findElement(By.xpath("//ul[@class = 'dropdown-list']//li[text()='Birla Vishwa Karma']")).click();
        dropdown.get(1).click();
        dropdown.get(1).findElement(By.xpath("//ul[@class = 'dropdown-list']//li[text()='Civil Engineering']")).click();
        dropdown.get(2).click();
        dropdown.get(2).findElement(By.xpath("//ul[@class = 'dropdown-list']//li[text()='Frontend']")).click();

    }
}




