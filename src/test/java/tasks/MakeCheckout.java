package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterfaces.LoginPage;
import userinterfaces.SaucedemoPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class MakeCheckout {
    public static Performable fillDeliveryForm(String pais, String firstName, String lastName, String company, String address, String city, String province) {
        return Task.where("{0} fill delivery form with pais, last_name, company, address, city and province ",
                Click.on(SaucedemoPage.BTN_LOGIN),
                Enter.theValue(email).into(LoginPage.TXT_EMAIL),
                Enter.theValue(password).into(LoginPage.TXT_PASSWORD),
                Click.on(LoginPage.BTN_SIGN_IN),
                WaitUntil.the(SaucedemoPage.BTN_HOME, isVisible()).forNoMoreThan(10).seconds());

    }
}
