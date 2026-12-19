package pe.edu.cibertec.ciberenvios.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public final class LoginPage {
    private LoginPage() {}
    private static Target id(String id) {
        return Target.the(id).located(AppiumBy.id(id));
    }
    public static final Target TITULO = id("lbl_titulo_login");
    public static final Target USUARIO = id("inp_usuario");
    public static final Target CLAVE = id("inp_clave");
    public static final Target INGRESAR = id("btn_ingresar");
    public static final Target ERROR_USUARIO = id("err_usuario");
    public static final Target ERROR_CLAVE = id("err_clave");
    public static final Target ERROR_LOGIN = id("err_login");
}
