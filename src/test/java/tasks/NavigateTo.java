package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import userinterfaces.SaucedemoPage;

public class NavigateTo {
    public static Performable theSearchHomePage() {
            return Task.where("{0} opens the saucedemo shopify page",
                    Open.browserOn().the(SaucedemoPage.class));

    }


}
