package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.CatalogPage;
import edu.pe.cibertec.shooping.ui.CheckoutPage;
import edu.pe.cibertec.shooping.ui.LoginScreen;
import edu.pe.cibertec.shooping.ui.ShippingPage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;


import java.time.Duration;
import java.util.Collections;

public class CheckoutSteps {

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductosEnElCarrito(){
        OnStage.theActorCalled("Usuario");
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.EMAIL_FIELD, isVisible())
                        .forNoMoreThan(15).seconds(),
                Login.withCredentials("user1@test.com", "password1"),
                WaitUntil.the(CatalogPage.SEARCH_INPUT, isVisible())
                        .forNoMoreThan(15).seconds(),
                Enter.theValue("Laptop HP Pavilion").into(CatalogPage.SEARCH_INPUT),
                WaitUntil.the(CatalogPage.ADD_TO_CART_BUTTON, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CatalogPage.ADD_TO_CART_BUTTON)
        );


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CatalogPage.CART_ICON, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CatalogPage.CART_ICON)
        );

        boolean productoVisible = theActorInTheSpotlight().asksFor(
                Visibility.of(CheckoutPage.CART_PRODUCT_NAME.of("Laptop HP Pavilion"))
        );
        Assertions.assertTrue(productoVisible, "El producto no se agregó correctamente al carrito");
    }


    @When("procede al checkout")
    public void procedeAlCheckout(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CheckoutPage.PROCEED_TO_CHECKOUT_BUTTON, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.PROCEED_TO_CHECKOUT_BUTTON)
        );
    }


    @And("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ShippingPage.ADDRESS_INPUT, isVisible())
                        .forNoMoreThan(10).seconds(),
                Enter.theValue("Jr. Los Olivos 456").into(ShippingPage.ADDRESS_INPUT),
                Enter.theValue("Lima").into(ShippingPage.CITY_INPUT),
                Enter.theValue("15037").into(ShippingPage.POSTAL_CODE_INPUT),
                Enter.theValue("4111111111111111").into(ShippingPage.CARD_NUMBER_INPUT),
                Enter.theValue("12/28").into(ShippingPage.CARD_EXPIRY_INPUT),
                Enter.theValue("123").into(ShippingPage.CARD_CVV_INPUT)


        );

    }

    @And("confirma la compra")
    public void confirmaLaCompra(){

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        try {
            org.openqa.selenium.WebDriver driver = net.serenitybdd.screenplay.abilities.BrowseTheWeb.as(theActorInTheSpotlight()).getDriver();
            io.appium.java_client.AppiumDriver appiumDriver = (io.appium.java_client.AppiumDriver) driver;

            org.openqa.selenium.interactions.PointerInput finger = new org.openqa.selenium.interactions.PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
            org.openqa.selenium.interactions.Sequence swipe = new org.openqa.selenium.interactions.Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(java.time.Duration.ZERO, org.openqa.selenium.interactions.PointerInput.Origin.viewport(), 500, 1200));
            swipe.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(java.time.Duration.ofMillis(600), org.openqa.selenium.interactions.PointerInput.Origin.viewport(), 500, 400));
            swipe.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));

            appiumDriver.perform(java.util.Collections.singletonList(swipe));

            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("El scroll nativo falló, se procederá al clic directo: " + e.getMessage());
        }

        theActorInTheSpotlight().attemptsTo(
                Click.on(ShippingPage.CONFIRM_BUTTON)
        );
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void deberiaVerElMensajeDeCompraExitosa(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ShippingPage.SUCCESS_MESSAGE, isVisible())
                        .forNoMoreThan(15).seconds()
        );

        String mensaje = theActorInTheSpotlight().asksFor(
                Text.of(ShippingPage.SUCCESS_MESSAGE)
        );
        Assertions.assertEquals("¡Pedido Confirmado!", mensaje,
                "No se encuentra el mensaje de compra exitosa");
    }


    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneElCarritoVacio(){
        OnStage.theActorCalled("Usuario");

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.EMAIL_FIELD, isVisible())
                        .forNoMoreThan(15).seconds(),
                Login.withCredentials("user1@test.com", "password1"),
                WaitUntil.the(CatalogPage.SEARCH_INPUT, isVisible())
                        .forNoMoreThan(15).seconds()
        );

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CatalogPage.CART_ICON, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CatalogPage.CART_ICON)
        );

        boolean mensajeVisible = theActorInTheSpotlight().asksFor(
                Visibility.of(CheckoutPage.EMPTY_CART_MESSAGE)
        );
        Assertions.assertTrue(mensajeVisible, "No se muestra el mensaje de carrito vacio");

    }


    @When("intenta proceder al checkout")
    public void intentaProcederAlCheckout(){

        Boolean botonPresente = theActorInTheSpotlight().asksFor(
                net.serenitybdd.screenplay.questions.Presence.of(CheckoutPage.PROCEED_TO_CHECKOUT_BUTTON)
        );

        if (botonPresente) {
            theActorInTheSpotlight().attemptsTo(
                    Scroll.to(CheckoutPage.PROCEED_TO_CHECKOUT_BUTTON),
                    Click.on(CheckoutPage.PROCEED_TO_CHECKOUT_BUTTON)
            );
        }
    }



    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio(){
        boolean mensajeVisible = theActorInTheSpotlight().asksFor(
                Visibility.of(CheckoutPage.EMPTY_CART_MESSAGE)
        );
        Assertions.assertTrue(mensajeVisible, "El mesnaje de carrito vacia no esta visible");
    }

    @And("confirma la compra sin ingresar dirección de envío")
    public void confirmaLaCompraSinIngresarDirecciónDeEnvío(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        try {
            org.openqa.selenium.WebDriver driver = net.serenitybdd.screenplay.abilities.BrowseTheWeb.as(theActorInTheSpotlight()).getDriver();
            io.appium.java_client.AppiumDriver appiumDriver = (io.appium.java_client.AppiumDriver) driver;

            org.openqa.selenium.interactions.PointerInput finger = new org.openqa.selenium.interactions.PointerInput(
                    org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
            org.openqa.selenium.interactions.Sequence swipe = new org.openqa.selenium.interactions.Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(java.time.Duration.ZERO,
                    org.openqa.selenium.interactions.PointerInput.Origin.viewport(), 500, 1200));
            swipe.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(java.time.Duration.ofMillis(600),
                    org.openqa.selenium.interactions.PointerInput.Origin.viewport(), 500, 400));
            swipe.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));

            appiumDriver.perform(java.util.Collections.singletonList(swipe));

            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("El scroll nativo falló: " + e.getMessage());
        }

        theActorInTheSpotlight().attemptsTo(
                Click.on(ShippingPage.ADDRESS_INPUT),
                Enter.theValue("").into(ShippingPage.ADDRESS_INPUT)
        );

        theActorInTheSpotlight().attemptsTo(
                Click.on(ShippingPage.CONFIRM_BUTTON)
        );
    }

    @Then("deberia ver un mensaje de error indicando que la dirección es obligatoria")
    public void deberiaVerUnMensajeDeErrorIndicandoQueLaDirecciónEsObligatoria(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ShippingPage.ADDRESS_ERROR_MESSAGE, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        String mensajeError = theActorInTheSpotlight().asksFor(
                Text.of(ShippingPage.ADDRESS_ERROR_MESSAGE)
        );

        Assertions.assertTrue(
                mensajeError.toLowerCase().contains("dirección") ||
                        mensajeError.toLowerCase().contains("obligatoria"),
                "No se muestra el mensaje de error de direccion obligatoria. Mensaje: " + mensajeError
        );
    }




}
