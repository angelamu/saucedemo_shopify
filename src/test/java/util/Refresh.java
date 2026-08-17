package util;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;


public class Refresh {
    public static Performable thePage() {
        return Task.where("{0} refresh Page",
                actor -> {
                    WebDriver driver = BrowseTheWeb.as(actor).getDriver();
                    driver.navigate().refresh();

                });
    }
}
