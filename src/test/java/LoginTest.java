import com.microsoft.playwright.Page;
import com.mycompany.archanaplaywright.LoginPage;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest extends BaseTest {

    @Test
    void testSuccessfullLogin() {
        LoginPage loginpage = new LoginPage(page);
        loginpage.navigate();
        loginPage.login("admin","admin");
        page.waitForURL("**/login1");
        assertEquals("Admin Home",page.title());
        page.pdf(new Page.PdfOptions().setPath(Paths.get("AdminHomePage.pdf")).setFormat("A4"));
        System.out.println("PDF generated:AdminHomePage.pdf");
    }
}

       


    

    