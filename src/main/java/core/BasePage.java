package core;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.logging.Logger;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

//get Element
    protected WebElement getElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

//Click Element - Locator Version
    protected void clickElement(By locator) {
        getElement(locator).click();
    }

    //Click Element - WebElement Version
    protected void clickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    //set text - Locator version
    protected void setText(By locator, String text) {
        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(text);
    }

//set text- webelement version
    protected void setText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }


//Get text - locator version
    protected String getText(By locator) {
        return getElement(locator).getText();
    }

//Get text - webelement version
    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

//Is Element Present
    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }


// Is Element Visibile - locator version
    protected boolean isElementVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }


// Is Element Visible - webelement version
    protected boolean isElementVisible(WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }


// Highlight Element - Locator version
    protected void highlightElement(By locator) {
        WebElement element = getElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }


// Hightlight Element - Webelement version
    protected void highlightElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }

    //wait until Element visible - locator version
    protected WebElement waitUntilElementVisible(By locator, int waitTimeInSec) {
        WebDriverWait customwait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSec));
        return customwait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }


// wait until Element visible - webelement version
    protected WebElement waitUntilElementVisible(WebElement element, int waitTimeInSec) {
        WebDriverWait customwait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSec));
        return customwait.until(ExpectedConditions.visibilityOf(element));

    }


//wait until element enabled - locator version
    protected WebElement waitUntilElementEnabled(By locator, int waitTimeInSec) {
        WebDriverWait customwait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSec));
        return customwait.until(ExpectedConditions.elementToBeClickable(locator));

    }


//wait until element enabled - webelement version
    protected WebElement waitUntilElementEnabled(WebElement element, int waitTimeInSec) {
        WebDriverWait customwait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSec));
        return customwait.until(ExpectedConditions.elementToBeClickable(element));

    }


//get elements
    protected List<WebElement> getElements(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

//get elements text
    protected List<String> getElementsText(By locator) {
        List<WebElement> elements = getElements(locator);
        List<String> texts = new ArrayList<>();
        for (WebElement element : elements) {
            texts.add(element.getText());}
        return texts;
    }

//jsclick - locator version
    protected void jsClick(By locator) {
        WebElement element = getElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
        System.out.println("Clicked on element using JavaScript: " + locator);
    }

//jsclick -webelement version
    protected void jsClick(WebElement element) {
        highlightElement(element);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
        System.out.println("Clicked on element using JavaScript: " + element);
    }

//jsGetText - locator version
    protected String jsGetText(By locator) {
        WebElement element = getElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String text = (String) js.executeScript("return arguments[0].textContent;", element);
        return text;

    }


//jsGetText - webelement version
    protected String jsGetText(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String text = (String) js.executeScript("return arguments[0].textContent;", element);
        return text;
    }

//scroll to element - locator version
    protected void scrollToElement(By locator) {
        WebElement element = getElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        System.out.println("Scrolled to element: " + locator);
    }


//scroll to element - webelement version
    protected void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        System.out.println("Scrolled to element: " + element);
    }


//scroll to offset
    protected void scrollToOffset(int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
        System.out.println("Scrolled to offset: (" + x + ", " + y + ")");
    }

//switch to frame by locator
    protected void switchToFrame(By locator) {
        WebElement frameElement = getElement(locator);
        driver.switchTo().frame(frameElement);
        System.out.println("Switched to frame: " + locator);

    }

//Switch to frame by index
    protected void switchToFrame(int index) {
        driver.switchTo().frame(index);
        System.out.println("Switched to frame with index: " + index);
    }

//switch to frame by webelement
    protected void switchToFrame(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
        System.out.println("Switched to WebElement frame");
    }

//switch to window by index
    protected void switchToWindowByIndex(int index) {
        List<String> windows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(windows.get(index));
        System.out.println("Switched to window with index: " + index);
    }

//switch to window by title
    protected void switchToWindowByTitle(String expectedTitle) {
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            driver.switchTo().window(window);
            if (driver.getTitle().contains(expectedTitle)) {
                System.out.println("Switched to window with title: " + driver.getTitle());
                break;
            }
        }
    }

//accept alert
    protected void acceptAlert() {
        driver.switchTo().alert().accept();
        System.out.println("Alert accepted");
    }

    //dismiss alert
    protected void dismissAlert() {
        driver.switchTo().alert().dismiss();
        System.out.println("Alert dismissed");
    }

    //get alert text
    protected void getAlertText() {
        String alertText = driver.switchTo().alert().getText();
        System.out.println("Alert text: " + alertText);
    }


    //select dropdown - locator version
    protected void selectDropdown(By locator, String mode, String content) {
        WebElement dropdown = getElement(locator);
        Select select = new Select(dropdown);

        switch(mode.toLowerCase()){
            case "index" : select.selectByIndex(Integer.valueOf(content)); break;
            case "value" : select.selectByValue(content); break;
            case "text" : select.selectByVisibleText(content); break;
        }
    }

//select dropdown - webelement version
    protected void selectDropdown(WebElement element, @NonNull String mode, String content) {
        Select select = new Select(element);

        switch(mode.toLowerCase()){
            case "index" : select.selectByIndex(Integer.valueOf(content)); break;
            case "value" : select.selectByValue(content); break;
            case "text" : select.selectByVisibleText(content); break;
        }
    }


//move mouse to Element - locator version
    protected void moveMouseToElement(By locator){
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

//move mouse to Element - webelement version
    protected void moveMouseToElement(WebElement element){
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }


//mouse click - locator version
    protected void mouseClick(By locator){
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        actions.click(element).perform();
    }

//mouse click - webelement version
    protected void mouseClick(WebElement element){
        Actions actions = new Actions(driver);
        actions.click(element).perform();
    }


//drag and drop   - Locator version
        protected void dragAndDrop(By sourceLocator, By targetLocator){
        WebElement source = getElement(sourceLocator);
        WebElement target = getElement(targetLocator);
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();
    }

// drag and drop - webelement version
     protected void dragAndDrop(WebElement source, WebElement target){
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();
    }

//action click - locator version
    protected void actionClick(By locator){
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        actions.click(element).perform();
    }

//action click - webelement version
    protected void actionClick(WebElement  element){
        Actions actions = new Actions(driver);
        actions.click(element).perform();
    }


 //action double click - locator version
    protected void actionDoubleClick(By locator){
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

//action double click - webelement version
   protected void actionDoubleClick(WebElement  element){
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }


//action right click - locator version
    protected void actionRightClick(By locator){
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

//action right click - webelement version
    protected void actionRightClick(WebElement  element){
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

//key press
      protected void keyPress(Keys key){
        Actions actions = new Actions(driver);
        actions.sendKeys(key).perform();
    }

//upload file
    protected void uploadFile(By locator, String filePath){
        WebElement uploadElement = getElement(locator);
        uploadElement.sendKeys(filePath);
    }


// Is File Downloaded
    protected boolean isFileDownloaded(String fileName){
        String downloadPath = System.getProperty("user.home") + "\\Downloads";
        File downloadFolder = new File(downloadPath);
        File[] files = downloadFolder.listFiles();
        if(files != null){
            for(File file : files){
                if(file.getName()
                        .equalsIgnoreCase(fileName)){
                    return true;}
            }
        }
        return false;
    }


    }






