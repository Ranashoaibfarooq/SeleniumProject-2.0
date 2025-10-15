package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UserRegistration extends BasePage {

    public UserRegistration(WebDriver driver){
        super(driver);
    }

    // ===== Locators =====
    @FindBy(xpath = "//input[@placeholder='First Name']")
    WebElement firstName;

    @FindBy(xpath = "//input[@placeholder='Last Name']")
    WebElement lastName;

    @FindBy(xpath = "//textarea[@class='form-control ng-pristine ng-untouched ng-valid']")
    WebElement address;

    @FindBy(xpath = "//input[@type='email']")
    WebElement email;

    @FindBy(xpath = "//input[@type='tel']")
    WebElement phone;

    @FindBy(xpath = "//input[@value='Male']")
    WebElement maleGender;

    @FindBy(xpath = "//input[@value='FeMale']")
    WebElement femaleGender;

    // Hobbies checkboxes
    @FindBy(xpath = "//input[@value='Cricket']")
    WebElement hobbyCricket;

    @FindBy(xpath = "//input[@value='Movies']")
    WebElement hobbyMovies;

    @FindBy(xpath = "//input[@value='Hockey']")
    WebElement hobbyHockey;

    // Multi-select dropdown (Languages)
    @FindBy(id = "msdd")
    WebElement languagesDropdown;

    // Skills dropdown
    @FindBy(id = "Skills")
    WebElement skills;

    // Country dropdown
    @FindBy(id = "countries")
    WebElement country;

    // Select Country (custom dropdown)
    @FindBy(id = "country")
    WebElement selectCountryDropdown;

    // DOB
    @FindBy(id = "yearbox")
    WebElement yearDropdown;

    @FindBy(xpath = "//select[@placeholder='Month']")
    WebElement monthDropdown;

    @FindBy(id = "daybox")
    WebElement dayDropdown;

    // Passwords
    @FindBy(id = "firstpassword")
    WebElement password;

    @FindBy(id = "secondpassword")
    WebElement confirmPassword;

    // File Upload
    @FindBy(xpath = "//input[@id='imagesrc']")
    WebElement photoUpload;

    // Buttons
    @FindBy(id = "submitbtn")
    WebElement submitButton;

    @FindBy(id = "Button1")
    WebElement refreshButton;


    // ===== METHODS =====

    public void setFirstName(String fname) {
        firstName.sendKeys(fname);
    }

    public void setLastName(String lname) {
        lastName.sendKeys(lname);
    }

    public void setAddress(String addr) {
        address.sendKeys(addr);
    }

    public void setEmail(String mail) {
        email.sendKeys(mail);
    }

    public void setPhone(String ph) {
        phone.sendKeys(ph);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Male")) {
            maleGender.click();
        } else {
            femaleGender.click();
        }
    }

    public void selectHobby(String hobby) {
        switch(hobby.toLowerCase()) {
            case "cricket":
                hobbyCricket.click();
                break;
            case "movies":
                hobbyMovies.click();
                break;
            case "hockey":
                hobbyHockey.click();
                break;
        }
    }

    public void uploadPhoto(String filePath) {
        photoUpload.sendKeys(filePath);
    }

    public void selectSkill(String skillName) {
        Select select = new Select(skills);
        select.selectByVisibleText(skillName);
    }

    public void selectCountryNormal(String countryName) {
        Select select = new Select(country);
        select.selectByVisibleText(countryName);
    }
    public void selectCountryCustom(String CustomCountryName) {
        Select select = new Select(selectCountryDropdown);
        select.selectByVisibleText(CustomCountryName);
    }


        public void selectDateOfBirth(String year, String month, String day) {
        new Select(yearDropdown).selectByVisibleText(year);
        new Select(monthDropdown).selectByVisibleText(month);
        new Select(dayDropdown).selectByVisibleText(day);
    }

    public void setPassword(String pass) {
        password.sendKeys(pass);
    }

    public void setConfirmPassword(String confPass) {
        confirmPassword.sendKeys(confPass);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public void clickRefresh() {
        refreshButton.click();
    }
}
