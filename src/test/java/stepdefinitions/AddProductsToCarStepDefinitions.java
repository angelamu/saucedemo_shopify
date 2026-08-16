package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import tasks.AddProduct;
import tasks.Authenticate;

import userinterfaces.SaucedemoPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AddProductsToCarStepDefinitions {

    @Before
    public void prepararEscenario(){
        OnStage.setTheStage(new OnlineCast());
    }
    @Given("{string} wants to make a purchase")
    public void wants_to_make_a_purchase(String actorName) {
        theActorCalled(actorName).wasAbleTo(Open.browserOn().the(SaucedemoPage.class));
    }
    @When("he authenticates on the page using a email {string}, and password {string}")
    public void he_authenticates_on_the_page_using_a_email_and_password(String string, String string2) {
       theActorInTheSpotlight().attemptsTo(Authenticate.withCredentials(string, string2));
    }
    @When("he add products to the shopping car")
    public void he_add_products_to_the_shopping_car() {
        theActorInTheSpotlight().attemptsTo(AddProduct.toCar());
    }
    @When("he fills out the delivery form in checkout pais {string}, first name {string}, last name {string}, company {string}, address {string}, ciudad {string}, provincia {string}")
    public void he_fills_out_the_delivery_form_in_checkout_pais_first_name_last_name_company_address_ciudad_provincia(String string, String string2, String string3, String string4, String string5, String string6, String string7) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("he should see the products in the car {string}, {string}")
    public void he_should_see_the_products_in_the_car(String string, String string2) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
}
