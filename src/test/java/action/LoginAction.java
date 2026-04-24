package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginAction {
    static void loginAction(WebDriver driver, String email, String firstName, String lastName,
                            String company, String phone, String country, String interest, String comment) {

        WebElement emailElement = driver.findElement(By.id("Email"));
        emailElement.sendKeys(email);

        WebElement firstNameElement = driver.findElement(By.id("FirstName"));
        firstNameElement.sendKeys(firstName);

        WebElement lastNameElement = driver.findElement(By.id("LastName"));
        lastNameElement.sendKeys(lastName);

        WebElement companyElement = driver.findElement(By.id("Company"));
        companyElement.sendKeys(company);

        WebElement phoneElement = driver.findElement(By.id("Phone"));
        phoneElement.sendKeys(phone);

        WebElement countryElement = driver.findElement(
                By.xpath("//select[@id='Country']/option[text()='" + country + "']"));
        countryElement.click();

        WebElement interestElement = driver.findElement(
                By.xpath("//select[@id='Solution_Interest__c']/option[text()='" + interest + "']"));
        interestElement.click();

        WebElement commentElement = driver.findElement(By.id("Sales_Contact_Comments__c"));
        commentElement.sendKeys(comment);

        WebElement checkbox = driver.findElement(By.id("LblmktoCheckbox_47937_0"));
        checkbox.click();
    }

    public static void performLogin(WebDriver driver, String s, String s1, String string, String string1, String s2, String string2, String s3, String string3) {
    }
}
