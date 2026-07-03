import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;


public class OrangeHRMTest extends BasePage{

    public OrangeHRMTest(WebDriver driver) {
        super(driver);
    }

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


        OrangeHRMTest test = new OrangeHRMTest(driver);

        // Login

        test.setText(By.name("username"),"Admin");
        test.setText(By.name("password"),"admin123");
        test.clickElement(By.xpath("//button[@type='submit']"));


        test.clickElement(By.xpath("//span[text()='Admin']"));

        By adminMenuItems = By.xpath("//nav[@aria-label='Topbar Menu']//li");

        List<WebElement> elements = test.getElements(adminMenuItems);
        System.out.println("Total Elements Found : " + elements.size());

        List<String> menuNames = test.getElementsText(adminMenuItems);
        System.out.println("Menu Names:");

        for(String menu : menuNames){

            System.out.println(menu);

        }

    }



}
