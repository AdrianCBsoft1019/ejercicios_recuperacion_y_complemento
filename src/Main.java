import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("https://playwrightlab.github.io/index.html");

            WebElement btnDisable = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[normalize-space()='Disable Input']")));
            WebElement btnEnable = driver.findElement(By.xpath("//button[normalize-space()='Enable Input']"));
            By campoLocator = By.xpath("//button[normalize-space()='Disable Input']/ancestor::*[.//input[@type='text']][1]//input[@type='text']");
            WebElement campo = driver.findElement(campoLocator);

            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btnDisable);
            System.out.println("Estado inicial del campo: " + (campo.isEnabled() ? "HABILITADO" : "DESHABILITADO"));

            String texto1 = "Taller integrador ADSO";
            wait.until(ExpectedConditions.elementToBeClickable(campoLocator));
            campo.sendKeys(texto1);

            String valor1 = campo.getDomProperty("value");
            if (texto1.equals(valor1)) {
                System.out.println("el valor leído coincide:" + valor1);
            } else {
                System.out.println("ERROR: se esperaba '" + texto1 + "' pero se leyó '" + valor1 + "'");
            }

            btnDisable.click();
            wait.until(d -> !d.findElement(campoLocator).isEnabled());
            System.out.println("el campo quedo DESHABILITADO");

            btnEnable.click();
            wait.until(ExpectedConditions.elementToBeClickable(campoLocator));
            System.out.println("el campo volvio a estar HABILITADO");
            campo.clear();
            String texto2 = "Prueba automatizada final";
            campo.sendKeys(texto2);

            String valor2 = campo.getDomProperty("value");
            if (texto2.equals(valor2)) {
                System.out.println("valor final correcto :" + valor2);
            } else {
                System.out.println("valor final incorrecto :" + valor2);
            }
        } catch (Exception e) {
            System.out.println("Error de ejecucion en Actividad 1: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
