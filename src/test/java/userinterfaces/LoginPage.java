package userinterfaces;


import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {

    public static final Target TXT_EMAIL = Target.the("campo de correo electrónico")
            .located(By.name("customer[email]"));

    public static final Target TXT_PASSWORD = Target.the("campo de contraseña")
            .located(By.name("customer[password]"));

    public static final Target BTN_SIGN_IN = Target.the("botón de inicio de sesión")
            .located(By.xpath("//input[@value = 'Sign In']"));
}
