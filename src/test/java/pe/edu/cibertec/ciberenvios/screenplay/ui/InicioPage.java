package pe.edu.cibertec.ciberenvios.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public final class InicioPage {
    private InicioPage() {}
    private static Target id(String id) {
        return Target.the(id).located(AppiumBy.id(id));
    }
    public static final Target SALUDO = id("lbl_bienvenida");
    public static final Target CODIGO = id("inp_codigo");
    public static final Target RASTREAR = id("btn_rastrear");
    public static final Target ENVIAR = id("btn_enviar");
}
