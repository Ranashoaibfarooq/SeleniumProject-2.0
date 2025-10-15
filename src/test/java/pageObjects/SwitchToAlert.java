package pageObjects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SwitchToAlert extends BasePage {

    public SwitchToAlert(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------
    @FindBy(linkText = "SwitchTo")
    private WebElement switchToMenu;

    @FindBy(xpath = "//a[normalize-space()='Alerts']")
    private WebElement alertsTab;

    @FindBy(xpath = "//a[normalize-space()='Alert with OK']")
    private WebElement alertWithOkTab;

    @FindBy(xpath = "//button[@class='btn btn-danger']")
    private WebElement alertOkButton;

    @FindBy(xpath = "//a[normalize-space()='Alert with OK & Cancel']")
    private WebElement alertWithOkAndCancelTab;

    @FindBy(xpath = "//button[@class='btn btn-primary']")
    private WebElement alertOkCancelButton;

    @FindBy(xpath = "//a[normalize-space()='Alert with Textbox']")
    private WebElement alertTextTab;

    @FindBy(xpath = "//button[@class='btn btn-info']")
    private WebElement alertTextButton;





    // ---------- Actions ----------
    public void openSwitchToMenu() {
        switchToMenu.click();
        System.out.println("Opened 'SwitchTo' menu.");
    }

    public void openAlertsTab() {
        alertsTab.click();
        System.out.println("Opened 'Alerts' tab.");
    }

    public void openAlertWithOkTab() {
        alertWithOkTab.click();
        System.out.println("Opened 'Alert with OK' tab.");
    }

    public void triggerAlertWithOk() {
        alertOkButton.click();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert appeared: " + alert.getText());
        alert.accept();
        System.out.println("Alert accepted successfully.");
    }

    public void openAlertWithOkAndCancelTab() {
        alertWithOkAndCancelTab.click();
        System.out.println("Opened 'Alert with OK & Cancel' tab.");
    }

    public void triggerAlertWithOkAndCancelToDismiss() {
        alertOkCancelButton.click();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert appeared: " + alert.getText());
        alert.dismiss();
        System.out.println("Alert dismissed successfully.");
    }

    public void triggerAlertWithOkAndCancelToAccept() {
        alertOkCancelButton.click();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert appeared: " + alert.getText());
        alert.accept();
        System.out.println("Alert accepted successfully.");
    }

    public void openAlertWithTextTab() {
        alertTextTab.click();
        System.out.println("Opened 'Alert with OK & Cancel' tab.");
    }

    public void triggerAlertWithText(String inputText) {
        alertTextButton.click();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert appeared: " + alert.getText());
        alert.sendKeys(inputText);
        alert.accept();
        System.out.println("Alert accepted successfully with input: " + inputText);
    }




}

