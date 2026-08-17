package userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CatalogPage extends PageObject {

    public static final Target FIRST_PRODUCT = Target.the("primer producto de la lista")
            .located(By.xpath("//div[@class = 'four columns alpha']"));

    public static final Target SECOND_PRODUCT = Target.the("segundo producto de la lista")
            .located(By.xpath("//div[@class = 'four columns omega']"));

    public static final Target BTN_MY_CART = Target.the("botón del carrito de compras")
            .located(By.id("minicart"));
    public static final Target BTN_ADD_TO_CART = Target.the("botón agregar al carrito")
            .located(By.xpath("//input[@value = 'Add to Cart']"));

    public static final Target LBL_CART_COUNT_BADGE = Target.the("contador del carrito")
            .located(By.xpath("//span[@id= 'cart-target-desktop']"));
}
