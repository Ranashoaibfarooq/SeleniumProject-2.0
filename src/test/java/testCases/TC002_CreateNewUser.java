package testCases;

import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.UserRegistration;
import testBase.BaseClass;

public class TC002_CreateNewUser extends BaseClass {

    @Test
    public void CreateNewUser(){
        HomePage hp = new HomePage(driver);
        hp.clickSkipLogin();

        UserRegistration ur = new UserRegistration(driver);

        // Fill personal info
        ur.setFirstName("Shoaib");
        ur.setLastName("Farooq");
        ur.setAddress("123 Test Street, Lahore");
        ur.setEmail("shoaib@testmail.com");
        ur.setPhone("0427889966");

        // Select gender
        ur.selectGender("Male");

        // Select hobbies
        ur.selectHobby("Cricket");
        ur.selectHobby("Movies");

        // Upload photo
        ur.uploadPhoto("C:\\Users\\ahamd\\Downloads\\screenshot\\Grace.PNG");

        // Select dropdowns
        ur.selectSkill("Java");
//        ur.selectCountryNormal("India");   // for <select> dropdown
        ur.selectCountryCustom("Japan");   // for Select2 custom dropdown      // custom dropdown (Select2)

        // Select Date of Birth
        ur.selectDateOfBirth("1993", "May", "12");

        // Enter passwords
        ur.setPassword("Test@1234");
        ur.setConfirmPassword("Test@1234");

        // Submit the form
        ur.clickSubmit();

        // Optional: Add assertion for success
        // Example: Check page title, or confirmation message
        String expectedTitle = "WebTable";
        String actualTitle = driver.getTitle();
        assert actualTitle.contains(expectedTitle) : "Registration failed!";
    }
}
