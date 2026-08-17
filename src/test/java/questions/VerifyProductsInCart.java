package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;

public class VerifyProductsInCart implements Question<Boolean> {

    private final List<String> expectedProducts;

    public VerifyProductsInCart(List<String> expectedProducts) {
        this.expectedProducts = expectedProducts;
    }

    public static VerifyProductsInCart contain(List<String> expectedProducts) {
        return new VerifyProductsInCart(expectedProducts);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        List<String> actualProducts = actor.recall("capturedProducts");

        for (String expectedProduct : expectedProducts) {
            if (!actualProducts.contains(expectedProduct)) {
                throw new RuntimeException("Expected product not found in the cart: " + expectedProduct);
            }
        }
        return true;
    }


}


