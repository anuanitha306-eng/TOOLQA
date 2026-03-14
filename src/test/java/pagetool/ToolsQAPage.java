package pagetool;




import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class ToolsQAPage {
    WebDriver driver;

    @FindBy(tagName = "a")
    List<WebElement> allLinks;

    @FindBy(xpath = "//span[text()='Selenium Training']")
    WebElement trainingLink;

    @FindBy(xpath = "/html/body/div[1]/div[1]/div[1]/div/div[2]/div[4]/div[1]/a")
    WebElement enrollBtn;

    @FindBy(name = "firstName")
    WebElement firstName;

    @FindBy(name = "lastName")
    WebElement lastName;

    @FindBy(name = "email")
    WebElement email;

    @FindBy(name = "mobile")
    WebElement mobile;

    public ToolsQAPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getTotalLinks() {
        return allLinks.size();
    }

    // Logic for Identifying Broken Links
    public void checkBrokenLinks() {
        for (WebElement link : allLinks) {
            String url = link.getAttribute("href");
            if (url == null || url.isEmpty()) {
                continue;
            }
            try {
                HttpURLConnection huc = (HttpURLConnection) (new URL(url).openConnection());
                huc.setRequestMethod("HEAD");
                huc.connect();
                int respCode = huc.getResponseCode();
                if (respCode >= 400) {
                    System.out.println(url + " is a broken link. Status: " + respCode);
                }
            } catch (Exception e) {
                System.out.println("Error checking link: " + url);
            }
        }
    }

    public void clickNewTabLink() {
        trainingLink.click();
    }

    public void fillForm(String fName, String lName, String mail, String mob) {
        enrollBtn.click();
        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
        email.sendKeys(mail);
        mobile.sendKeys(mob);
    }
}