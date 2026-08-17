package tasks;


import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterfaces.LoginPage;
import userinterfaces.SaucedemoPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isCurrentlyVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Authenticate {
    private final String email;
    private final String password;

    public Authenticate(String email, String password) {
        this.email = email;
        this.password = password;
    }
    public static Performable withCredentials(String email, String password) {
        return Task.where("{0} autenticate in saucedemo home page with email and password",
                Click.on(SaucedemoPage.BTN_LOGIN),
                Enter.theValue(email).into(LoginPage.TXT_EMAIL),
                Enter.theValue(password).into(LoginPage.TXT_PASSWORD),
                Click.on(LoginPage.BTN_SIGN_IN),
                WaitUntil.the(SaucedemoPage.BTN_HOME, isCurrentlyVisible()).forNoMoreThan(20).seconds());

    }

}
