package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriverException;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AsegurarVisible implements Interaction {
    private final Target objetivo;
    public AsegurarVisible(Target objetivo) { this.objetivo = objetivo; }
    public static AsegurarVisible en(Target objetivo) { return instrumented(AsegurarVisible.class, objetivo); }
    @Override public <T extends Actor> void performAs(T actor) {
        String id = objetivo.getName();
        if (!id.matches("[a-z_]+")) return;
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        if (driver.findElements(AppiumBy.id(id)).stream().anyMatch(e -> e.isDisplayed())) return;
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).setMaxSearchSwipes(10)" +
                ".scrollIntoView(new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/" + id + "\"))"));
        } catch (WebDriverException ignored) {
            // La espera explícita posterior informa si la pantalla no está disponible.
        }
    }
}
