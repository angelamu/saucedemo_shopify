package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterfaces.CatalogPage;
import userinterfaces.SaucedemoPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;


public class AddProduct{

    public static Performable  toCar() {
        return Task.where("{0} add product to car",
                Click.on(SaucedemoPage.BTN_HOME),
                Click.on(CatalogPage.FIRST_PRODUCT),
                Click.on(CatalogPage.BTN_ADD_TO_CART),
                WaitUntil.the(CatalogPage.LBL_CART_COUNT_BADGE, containsText("1")).forNoMoreThan(10).seconds(),
                Click.on(SaucedemoPage.BTN_HOME),
                Click.on(CatalogPage.SECOND_PRODUCT),
                Click.on(CatalogPage.BTN_ADD_TO_CART),
                WaitUntil.the(CatalogPage.LBL_CART_COUNT_BADGE, containsText("2")).forNoMoreThan(20).seconds(),
                Click.on(SaucedemoPage.BTN_HOME));
    }

}
