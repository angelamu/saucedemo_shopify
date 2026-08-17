package userinterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("https://sauce-demo.myshopify.com/")
public class SaucedemoPage extends PageObject {

    public static final Target BTN_SIGN_UP = Target.the("botón para registrarse")
            .located(By.id("customer_register_link"));

    public static final Target BTN_LOGIN = Target.the("botón de inicio de sesión")
            .located(By.id("customer_login_link"));

    public static final Target BTN_HOME = Target.the("enlace de inicio")
            .located(By.linkText("Home"));


}
