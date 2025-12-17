import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
public class BaseTest{ 
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;
    @BeforeAll
    static void setupAll(){
        playwright=Playwright.create();
    browser=playwright.chromium().launch(
    new BrowserType.LaunchOptions().setHeadless(false));
    }
    @AfterAll
    static void teardownAll(){
        browser.close();
        playwright.close();
    }
    @BeforeEach    
    void setup(){
        context=browser.newContext();
        page=context.newPage();
        }
@AfterEach
void teardown(){
    context.close();
    }
}
    
        
    
    
    
    
    
    
            
            
    

