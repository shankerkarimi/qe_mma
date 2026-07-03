import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;


public class OrangeHRMTest1 extends BasePage {

    public OrangeHRMTest1(WebDriver driver) {
        super(driver);
    }

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


        OrangeHRMTest1 test = new OrangeHRMTest1(driver);

        // Login

        test.setText(By.name("username"), "Admin");
        test.setText(By.name("password"), "admin123");
        test.clickElement(By.xpath("//button[@type='submit']"));


        test.clickElement(By.xpath("//span[text()='Admin']"));

       By recordsFoundLocator = By.xpath("//span[contains(.,'Records Found')]");
        String recordsText = test.getText(recordsFoundLocator);
        System.out.println("Records : " + recordsText);

        By statusLocator = By.xpath("//div[@role='row']//div[contains(@class,'oxd-table-cell')][5]");

        List<String> statuses =
                test.getElementsText(statusLocator);

        for(String status : statuses){

            Assert.assertTrue(status.equalsIgnoreCase("enabled") || status.equalsIgnoreCase("disabled"), status + " status is not matched with enabled or disabled");

            if(status.equalsIgnoreCase("Enabled")){

                System.out.println("PASS : " + status);

            }else{

                System.out.println("FAIL : " + status);
            }
        }





    }


}
