package pe.edu.cibertec.ciberenvios.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public final class DetallePage {
    private DetallePage() {}
    private static Target id(String id) {
        return Target.the(id).located(AppiumBy.id(id));
    }
    public static final Target ESTADO = id("lbl_estado");
    public static final Target CODIGO = id("lbl_codigo");
    public static final Target MAPA = id("bloque_mapa");
    public static final Target ANULAR = id("btn_anular");
    public static final Target ERROR = id("err_anular");
}
