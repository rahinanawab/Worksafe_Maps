package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Worksite extends BasePage{
    private final By addworksitetab = By.cssSelector("div[class='_sideBarScroller_123ft_14'] div:nth-child(1)");
    private final By createWorksiteButton = By.xpath("//div[@class='_TabHeader_1vq1m_12']//div/button[2]");
    private final By title = By.xpath("//input[@placeholder='Enter Title']");
    private final By worksitemanager = By.id("rc_select_1");
    private final By teammember = By.id("rc_select_2");
    private final By speedlimit = By.xpath("//input[@placeholder='Enter speed limit']");
    private final By description = By.xpath("//textarea[@placeholder='Enter Description']");
    private final By notification = By.cssSelector("._AddExtraDataFeild_1u6vy_344");
    private final By worksitenotification = By.xpath("//textarea[@placeholder='Worksite Notification Here']");
    private final By addnotificationbtn = By.xpath("//button[normalize-space()='Add Notification']");
    private final By closebtn = By.xpath("//button[@aria-label='Close']");
    private final By circlemap = By.xpath("//div[@class='_PolyCard_1fzsm_250']//div[1]");
    private final By addbtn = By.xpath("//button[normalize-space()='Add Worksite']");
    private final Random random = new Random();

    private String getRandomString(int length) {
        String characters = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            result.append(characters.charAt(random.nextInt(characters.length())));
        }
        return result.toString();
    }

    public void worksitetab() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        WebElement addworksiteField = wait.until(ExpectedConditions.presenceOfElementLocated(addworksitetab));
        Thread.sleep(2000);
        addworksiteField.click();
    }
    public void createButton() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        WebElement createworksitebtn = wait.until(ExpectedConditions.presenceOfElementLocated(createWorksiteButton));
        Thread.sleep(2000);
        createworksitebtn.click();
        Thread.sleep(500);

        driver.findElement(title).sendKeys(getRandomString(6));
        Thread.sleep(2000);

        WebElement worksitemanagerfield = wait.until(ExpectedConditions.presenceOfElementLocated(worksitemanager));
        Thread.sleep(2000);
        worksitemanagerfield.click();
        Thread.sleep(2000);

        List<WebElement> options = driver.findElements(By.xpath("//div[@id='rc_select_1_list']/following-sibling::div//div[@class='ant-select-item ant-select-item-option']"));
        if (!options.isEmpty()) {
            Random rand = new Random();
            int randomIndex = rand.nextInt(options.size());
            options.get(randomIndex).click();
            System.out.println("Selected option index of manager: " + randomIndex);
        } else {
            System.out.println("No options found.");
        }
        Thread.sleep(1000);
        WebElement teammemberField = wait.until(ExpectedConditions.presenceOfElementLocated(teammember));
        Thread.sleep(1000);
        teammemberField.click();
        List<WebElement> options1 = driver.findElements(By.xpath("//div[@id='rc_select_2_list']/following-sibling::div//div[@class='ant-select-item-option-content']"));
        if (options1.size() < 3) {
            System.out.println("Not enough options to select");
            return;
        }
        Random rand = new Random();
        Set<Integer> selectedIndexes = new HashSet<>();
        while (selectedIndexes.size() < 2) {
            selectedIndexes.add(rand.nextInt(options1.size()));
        }
        for (int index : selectedIndexes) {
            teammemberField.click();
            Thread.sleep(500);

            List<WebElement> refreshedOptions = driver.findElements(
                    By.xpath("//div[@id='rc_select_2_list']/following-sibling::div//div[@class='ant-select-item-option-content']")
            );
            if (index < refreshedOptions.size()) {
                refreshedOptions.get(index).click();
                System.out.println("Selected option index: " + index);
            }
            Thread.sleep(1000);
        }
        driver.findElement(speedlimit).clear();
        driver.findElement(speedlimit).sendKeys(".0");
        driver.findElement(description).sendKeys(getRandomString(6));
        driver.findElement(notification).click();
        driver.findElement(worksitenotification).sendKeys(getRandomString(6));
        driver.findElement(addnotificationbtn).click();
        Thread.sleep(500);

        driver.findElement(closebtn).click();
        driver.findElement(circlemap).click();
        driver.findElement(addbtn).click();


    }

}
