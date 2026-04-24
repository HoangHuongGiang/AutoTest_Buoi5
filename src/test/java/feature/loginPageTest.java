package feature;

import action.LoginAction;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ExcelUtils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class loginPageTest {
    private static final String EXCEL_PATH = "DataTest.xlsx";
    private static final String SHEET_NAME = "Sheet1";
    public static final String LOGIN_URL = "https://saucelabs.com/request-demo";
    public static final String COL_EMAIL = "Email";
    public static final String COL_FIRSTNAME = "Firs_tName";
    public static final String COL_LASTNAME = "Last_Name";
    public static final String COL_COMPANY = "Company";
    public static final String COL_PHONE = "Phone";
    public static final String COL_COUNTRY = "Country";
    public static final String COL_INTEREST = "Interest";
    public static final String COL_COMMENT = "Comments";

    public static void main(String[] args) {

        List<Map<String, String>> excelData = ExcelUtils.readExcelData(EXCEL_PATH, SHEET_NAME);

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            for (Map<String, String> rowData : excelData) {
                System.out.println("Đăng nhập với Email: " + rowData.get(COL_EMAIL));
                driver.get(LOGIN_URL);
                LoginAction.performLogin(driver, rowData.get(COL_EMAIL),
                        rowData.get(COL_FIRSTNAME),
                        rowData.get(COL_LASTNAME),
                        rowData.get(COL_COMPANY),
                        rowData.get(COL_PHONE),
                        rowData.get(COL_COUNTRY),
                        rowData.get(COL_INTEREST),
                        rowData.get(COL_COMMENT));
            }
        } finally {
            driver.quit();
        }
    }

}
