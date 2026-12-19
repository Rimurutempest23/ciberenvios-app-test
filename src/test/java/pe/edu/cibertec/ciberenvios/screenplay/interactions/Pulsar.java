package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Pulsar implements Interaction {
    private final Target objetivo;
    public Pulsar(Target objetivo) { this.objetivo = objetivo; }
    public static Pulsar en(Target objetivo) { return instrumented(Pulsar.class, objetivo); }
    @Override @Step("{0} pulsa #objetivo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(AsegurarVisible.en(objetivo),
                        WaitUntil.the(objetivo, isVisible()).forNoMoreThan(20).seconds(),
                        Click.on(objetivo));
    }
}
