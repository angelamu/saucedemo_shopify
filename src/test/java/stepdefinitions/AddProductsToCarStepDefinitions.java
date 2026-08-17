package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import net.serenitybdd.screenplay.Actor;
import questions.VerifyProductsInCart;
import tasks.AddProduct;
import tasks.Authenticate;
import util.CaptureProducts;

import tasks.MakeCheckout;
import tasks.NavigateTo;
import util.Refresh;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class AddProductsToCarStepDefinitions {


    @Given("{actor} wants to make a purchase")
    public void wants_to_make_a_purchase(Actor actor) {
       actor.wasAbleTo(NavigateTo.theSearchHomePage());
    }
    @When("{actor} authenticates on the page using a email {string}, and password {string}")
    public void he_authenticates_on_the_page_using_a_email_and_password(Actor actor,String string, String string2) {
       actor.attemptsTo(Authenticate.withCredentials(string, string2));
    }
    @When("{actor} add products to the shopping car")
    public void he_add_products_to_the_shopping_car(Actor actor) {
       actor.attemptsTo(AddProduct.toCar());
    }
    @When("{actor} fills out the delivery form in checkout pais {string}, first name {string}, last name {string}, company {string}, address {string}, ciudad {string}, provincia {string}")
    public void he_fills_out_the_delivery_form_in_checkout_pais_first_name_last_name_company_address_ciudad_provincia(Actor actor,String pais, String first_name, String last_name, String company, String address, String ciudad, String provincia) {

        actor.attemptsTo(MakeCheckout.fillDeliveryForm(pais, first_name, last_name, company, address, ciudad, provincia));
        actor.attemptsTo(Refresh.thePage());
    }
    @Then("{actor} should see the products in the car {string}, {string}")
    public void he_should_see_the_products_in_the_car(Actor actor, String product1, String product2) {
        List<String> expectedProducts = List.of(product1, product2);
        actor.attemptsTo(CaptureProducts.OfThePage());
        actor.should(seeThat(VerifyProductsInCart.contain(expectedProducts)));
        //theActorInTheSpotlight().should(seeThat(VerifyProductsInCart.contain(expectedProducts)));
    }
}
