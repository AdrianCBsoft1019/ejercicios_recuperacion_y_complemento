import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio3 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("https://qaplayground.vercel.app/");

            By botonLocator = By.xpath("//button[normalize-space()='Load Options']");
            By listaLocator = By.xpath("//button[normalize-space()='Load Options']/following::select[1]");
            WebElement boton = wait.until(ExpectedConditions.presenceOfElementLocated(botonLocator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", boton);
            Select lista = new Select(driver.findElement(listaLocator));
            int cantidadInicial = lista.getOptions().size();

            wait.until(ExpectedConditions.elementToBeClickable(botonLocator)).click();

            wait.until(d -> new Select(d.findElement(listaLocator)).getOptions().size() > cantidadInicial);
            lista = new Select(driver.findElement(listaLocator));
            int cantidadFinal = lista.getOptions().size();

            lista.selectByIndex(1);
            String texto1 = lista.getFirstSelectedOption().getText();
            String valor1 = lista.getFirstSelectedOption().getDomProperty("value");
            lista.selectByIndex(2);
            String texto2 = lista.getFirstSelectedOption().getText();
            String valor2 = lista.getFirstSelectedOption().getDomProperty("value");

            if (!valor1.equals(valor2)) {
                System.out.println("el valor seleccionado cambió ('" + valor1 + "' = '" + valor2 + "')");
            } else {
                System.out.println("el valor seleccionado no cambió");
            }
            System.out.println("Cantidad inicial de opciones: " + cantidadInicial);
            System.out.println("Cantidad final de opciones: " + cantidadFinal);
            System.out.println("Primera selección: " + texto1);
            System.out.println("Segunda selección: " + texto2);

        } finally {
            driver.quit();
        }
    }
}
