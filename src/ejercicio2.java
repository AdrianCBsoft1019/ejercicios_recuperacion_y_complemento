import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio2 {
    private static final String BASE = "https://the-internet.herokuapp.com/dynamic_loading";
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        boolean ejemplo1 = false;
        boolean ejemplo2 = false;
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            driver.get("https://the-internet.herokuapp.com/dynamic_loading");

            driver.get(BASE);
            driver.findElement(By.partialLinkText("Example 1")).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#start button"))).click();
            WebElement resultado1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
            String texto1 = resultado1.getText();
            ejemplo1 = "Hello World!".equals(texto1);
            System.out.println("Ejemplo 1 -> texto: '" + texto1 + "' -> " + (ejemplo1 ? "EXITOSO" : "FALLIDO"));

            driver.get(BASE);
            driver.findElement(By.partialLinkText("Example 2")).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#start button"))).click();
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("finish"), "Hello World!"));
            String texto2 = driver.findElement(By.id("finish")).getText();
            ejemplo2 = "Hello World!".equals(texto2);
            System.out.println("Ejemplo 2 -> texto: '" + texto2 + "' -> " + (ejemplo2 ? "EXITOSO" : "FALLIDO"));

            if (ejemplo1 && ejemplo2) {
                System.out.println("RESULTADO FINAL: ambas pruebas fueron exitosas.");
            } else {
                System.out.println("RESULTADO FINAL: al menos una prueba falló.");
            }
        } catch (Exception e) {
            System.out.println("Error de ejecución en Actividad 2: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
