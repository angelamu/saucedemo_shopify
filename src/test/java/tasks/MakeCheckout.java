package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import userinterfaces.CatalogPage;
import userinterfaces.SaucedemoPage;
import userinterfaces.ShopinCarPage;


public class MakeCheckout {
    public static Performable fillDeliveryForm(String pais, String firstName, String lastName, String company, String address, String city, String province) {
        return Task.where("{0} fill delivery form with pais, last_name, company, address, city and province ",
                Click.on(CatalogPage.BTN_MY_CART),
                Click.on(ShopinCarPage.CHECK_OUT_BTN),
                Click.on(ShopinCarPage.CHECKOUT_MY_CART_BTN),
                Enter.theValue(firstName).into(ShopinCarPage.FIRST_NAME_INPUT),
                Enter.theValue(lastName).into(ShopinCarPage.LAST_NAME_INPUT),
                Enter.theValue(company).into(ShopinCarPage.COMPANY),
                Enter.theValue(address).into(ShopinCarPage.ADDRESS),
                SelectFromOptions.byVisibleText(pais).from(ShopinCarPage.COUNTRY_SELECT),
                Enter.theValue(city).into(ShopinCarPage.CITY),
                SelectFromOptions.byVisibleText(province).from(ShopinCarPage.PROVINCIA));


    }
}
