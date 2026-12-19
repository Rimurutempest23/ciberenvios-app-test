package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public final class Opciones {
    private Opciones() {}
    public static Target destino(String ciudad) {
        return Target.the("destino " + ciudad).located(AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion\").text(\"" + ciudad + "\")"));
    }
    public static final Target ACEPTAR = Target.the("Aceptar diálogo")
        .located(AppiumBy.id("android:id/button1"));
}
