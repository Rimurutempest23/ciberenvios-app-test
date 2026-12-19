package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Escribir implements Interaction {
    private final Target objetivo;
    private final String valor;
    public Escribir(Target objetivo, String valor) { this.objetivo = objetivo; this.valor = valor; }
    public static Escribir en(Target objetivo, String valor) {
        return instrumented(Escribir.class, objetivo, valor);
    }
    @Override @Step("{0} completa #objetivo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(AsegurarVisible.en(objetivo),
                        WaitUntil.the(objetivo, isVisible()).forNoMoreThan(20).seconds(),
                        Clear.field(objetivo));
        if (!valor.isEmpty()) actor.attemptsTo(Enter.theValue(valor).into(objetivo));
    }
}
