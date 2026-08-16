package userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CatalogPage extends PageObject {
    public static final Target BTN_ADD_TO_CART = Target.the("botón agregar al carrito")
            .located(By.xpath("//input[@value = 'Add to Cart']"));

    public static final Target LBL_CART_COUNT_BADGE = Target.the("contador del carrito")
            .located(By.xpath("//span[@id= 'cart-target-desktop']"));
}
