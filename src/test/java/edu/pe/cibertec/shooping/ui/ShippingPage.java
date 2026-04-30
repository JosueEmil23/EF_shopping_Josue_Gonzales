package edu.pe.cibertec.shooping.ui;

import net.serenitybdd.screenplay.targets.Target;

public class ShippingPage {

    public static final Target ADDRESS_INPUT = Target.the("Campo direccion de envio")
            .locatedBy("//android.widget.EditText[1]");

    public static final Target CITY_INPUT = Target.the("Campo ciudad")
            .locatedBy("//android.widget.EditText[2]");

    public static final Target POSTAL_CODE_INPUT = Target.the("Codigo postal")
            .locatedBy("//android.widget.EditText[3]");

    public static final Target CARD_NUMBER_INPUT = Target.the("Numero de tarjeta")
            .locatedBy("(//android.widget.EditText)[4]");

    public static final Target CARD_EXPIRY_INPUT = Target.the("Fecha expiracion")
            .locatedBy("(//android.widget.EditText)[5]");

    public static final Target CARD_CVV_INPUT = Target.the("Codigo CVV")
            .locatedBy("(//android.widget.EditText)[6]");

    public static final Target CONFIRM_BUTTON = Target.the("Boton confirmar compra")
            .locatedBy("//android.widget.ScrollView/android.view.View[4]/android.widget.Button");

    public static final Target SUCCESS_MESSAGE = Target.the("Mensaje de compra exitosa")
            .locatedBy("//android.widget.TextView[@text='¡Pedido Confirmado!']");

    public static final Target ADDRESS_ERROR_MESSAGE = Target.the("Mensaje error dirección")
            .locatedBy("//android.widget.TextView[contains(@text, 'obligatoria') or contains(@text, 'requerida') or contains(@text, 'requerido')]");
}
