package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import userinterfaces.CatalogPage;

public class CartCount implements Question<String> {
    public static CartCount value() {
        return new CartCount();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CatalogPage.LBL_CART_COUNT_BADGE).answeredBy(actor).trim();
    }
}
