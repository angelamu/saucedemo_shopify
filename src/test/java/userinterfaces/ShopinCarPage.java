package userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ShopinCarPage extends PageObject {

    public static final Target CHECK_OUT_BTN = Target.the("Check Out button")
            .located(By.xpath("//input[@value='Check Out']"));
    public static final Target CHECKOUT_MY_CART_BTN = Target.the("Checkout My Cart button")
            .located(By.xpath("//input[@id='checkout']"));
    public static final Target COUNTRY_SELECT = Target.the("Country dropdown")
            .located(By.name("countryCode"));
    public static final Target FIRST_NAME_INPUT = Target.the("First Name input")
            .located(By.name("firstName"));
    public static final Target LAST_NAME_INPUT = Target.the("Last Name input")
            .located(By.name("lastName"));
    public static final Target COMPANY = Target.the("Company input")
            .located(By.name("company"));
    public static final Target ADDRESS = Target.the("Address input")
            .located(By.name("address1"));
    public static final Target APARTMENT = Target.the("Apartment input")
            .located(By.name("address2"));
    public static final Target PRODUCT_LIST = Target.the("Product list")
            .located(By.xpath("//div[@role='table']//div[contains(@class, '_1fragem5u _1fragemws dDm6x')]"));
    public static final Target CITY = Target.the("City input")
            .located(By.name("city"));
    public static final Target PROVINCIA = Target.the("Province input")
            .located(By.name("zone"));

}





