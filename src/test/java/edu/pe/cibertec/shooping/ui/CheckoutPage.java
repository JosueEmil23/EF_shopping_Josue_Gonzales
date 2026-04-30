package edu.pe.cibertec.shooping.ui;


import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {


    public static final Target PROCEED_TO_CHECKOUT_BUTTON = Target.the("Boton proceder al pago")
            .locatedBy("//android.widget.TextView[@text='Proceder al Pago']");


    public static final Target EMPTY_CART_MESSAGE = Target.the("Mensaje carrito vacio")
            .locatedBy("//android.widget.TextView[@text=\"Tu carrito está vacío\"]");

    public static final Target CART_PRODUCT_NAME = Target.the("Producto del carrito")
            .locatedBy("//android.widget.ImageView[@content-desc='{0}']");

    public static final Target PRODUCT_QUANTITY = Target.the("Cantidad del producto")
            .locatedBy("//android.widget.TextView[@text='1']");


}
