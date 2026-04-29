import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmployeeTest {

    WebDriver driver;

    @BeforeEach
    void setup() {
        // Esto descarga y configura el driver de Chrome automáticamente
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    void testGoogle() {
        // El test simplemente entra a Google para ver que Selenium funciona
        driver.get("https://www.google.com");
        System.out.println("Título de la web: " + driver.getTitle());
    }

    @AfterEach
    void tearDown() {
        // Cierra el navegador al terminar
        if (driver != null) {
            driver.quit();
        }
    }
}