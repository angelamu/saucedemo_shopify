package tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterfaces.CatalogPage;
import userinterfaces.SaucedemoPage;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.hasValue;


public class AddProduct implements Task {

    public static AddProduct toCar() {
        return Tasks.instrumented(AddProduct.class);
    }
    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(SaucedemoPage.FIRST_PRODUCT),
                Click.on(CatalogPage.BTN_ADD_TO_CART),
                WaitUntil.the(CatalogPage.LBL_CART_COUNT_BADGE, hasValue("1")).forNoMoreThan(10).seconds(),
                Click.on(SaucedemoPage.BTN_HOME),
                Click.on(SaucedemoPage.SECOND_PRODUCT),
                WaitUntil.the(CatalogPage.LBL_CART_COUNT_BADGE, hasValue("2")).forNoMoreThan(10).seconds(),
                Click.on(SaucedemoPage.BTN_HOME),
                Click.on(SaucedemoPage.BTN_MY_CART)
        );
    }
}
