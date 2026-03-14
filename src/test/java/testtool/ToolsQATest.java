package testtool;



import basepkg.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.Set;

public class ToolsQATest extends BaseTest {


    @Test
    public void executeExamTask() throws IOException {
    	
    	

        // Identify and count links
        System.out.println("Total links: " + ob.getTotalLinks());
        ob.checkBrokenLinks();

        // Switch to new tab
        String parentWindow = driver.getWindowHandle();
        ob.clickNewTabLink();
        
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // Verify title
        Assert.assertTrue(driver.getTitle().contains("Tools QA"), "Title mismatch!");

        //  Verify URL
        Assert.assertTrue(driver.getCurrentUrl().contains("selenium-training"), "URL mismatch!");

        //  Switch back
        driver.switchTo().window(parentWindow);

        //  Enroll and fill form
        ob.fillForm("Anitha", "K A", "anu34@gmail.com", "9876543210");

           }
}