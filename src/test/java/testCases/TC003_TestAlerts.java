package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pageObjects.BasePage;
import pageObjects.HomePage;
import pageObjects.SwitchToAlert;
import testBase.BaseClass;

import java.sql.Driver;

    public class TC003_TestAlerts extends BaseClass {


        @Test
        public void testAlerts() {

            System.out.println("===== Starting Alert Handling Test =====");

            HomePage homePage = new HomePage(driver);
            homePage.clickSkipLogin();
            System.out.println("Skipped login successfully.");

            SwitchToAlert alertPage = new SwitchToAlert(driver);

            // Handle "Alert with OK"
            alertPage.openSwitchToMenu();
            alertPage.openAlertsTab();
            alertPage.openAlertWithOkTab();
            alertPage.triggerAlertWithOk();

            // Handle "Alert with OK & Cancel"
            alertPage.openAlertWithOkAndCancelTab();
            alertPage.triggerAlertWithOkAndCancelToDismiss();
            alertPage.triggerAlertWithOkAndCancelToAccept();

            //Handle "Alert with TextBox"
            alertPage.openAlertWithTextTab();
            alertPage.triggerAlertWithText("Shoaib Automation Test");

            System.out.println("===== Alert Handling Test Completed Successfully =====");
        }
    }
