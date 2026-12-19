package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.ui.*;

public class Envios {
    public static Question<String> texto(Target target) { return Text.of(target).describedAs(target.getName()); }
    public static Question<String> codigoDetalle() { return texto(DetallePage.CODIGO); }
    public static Question<Boolean> mapaVisible() {
        return actor -> net.serenitybdd.screenplay.questions.Visibility.of(DetallePage.MAPA).answeredBy(actor);
    }
}
