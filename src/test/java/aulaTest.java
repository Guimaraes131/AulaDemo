import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class aulaTest {

    @Test
    public void loginTest() {

        //Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        //Quando: Inserido dados de usuário e senha válidos
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //Então: deverá ser redirecionado para a página https://www.saucedemo.com/inventory.html
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        driver.quit();
    }

    @Test
    public void loginTestEmptyUser() {

        //Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        //Quando: Inserida senha válida e deixado campo de username vazio
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //Então: deverá fechar a label de erro
        driver.findElement(By.className("error-button")).click();

        driver.quit();
    }

    @Test
    public void loginTestEmptyPassword() {

        //Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        //Quando: Inserido username válido e deixado campo password vazio
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("login-button")).click();

        //Então: deverá fechar a label de erro
        driver.findElement(By.className("error-button")).click();

        driver.quit();
    }

    @Test
    public void checkoutTestEmptyForm() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-notifications");
        options.addArguments("--incognito");

        // Acessando
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        // Fazendo login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Conferindo se está bem direcionado
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        // Entrando no carrinho
        driver.findElement(By.id("shopping_cart_container")).click();

        // Conferindo se está bem direcionado
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/cart.html");
        assert driver.findElement(By.id("checkout")).isDisplayed();

        // Entrando no checkout
        driver.findElement(By.id("checkout")).click();

        //Conferindo se está bem direcionado
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/checkout-step-one.html");
        assert driver.findElement(By.id("continue")).isDisplayed();

        // Concluindo checkout sem dados
        driver.findElement(By.id("continue")).click();

        driver.quit();
    }
}
