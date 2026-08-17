package util;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebElement;
import userinterfaces.ShopinCarPage;

import java.util.List;
import java.util.stream.Collectors;

public class CaptureProducts {

    public static Performable OfThePage() {
        return Task.where("{0} captures products of the page",
                actor -> {
                    List<String> productNames = BrowseTheWeb.as(actor).findAll(ShopinCarPage.PRODUCT_LIST).stream()
                            .map(WebElement::getText)
                            .map(String::trim)
                            .flatMap(text -> List.of(text.split("\\R")).stream())
                            .filter(line -> !line.isEmpty())
                            .distinct()
                            .collect(Collectors.toList());

                    actor.remember("capturedProducts", productNames); // Guarda los productos en la memoria del actor
                }
        );

    }
}
