package testPackage;
import org.openqa.selenium.chrome.ChromeDriver;
import     org.testng.annotations.Test;
import     org.openqa.selenium.WebDriver;

public class TestClass {
    @Test

    public void test() {
        System.out.println("Hello, TestNG");
        WebDriver Chromedriver = new ChromeDriver();  //Declaration + Assignation For variable
        System.out.println(Chromedriver);
        Chromedriver.quit();

    }
}
