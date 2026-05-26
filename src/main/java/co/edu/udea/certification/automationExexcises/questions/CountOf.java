package co.edu.udea.certification.automationExexcises.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class CountOf implements Question<Integer> {

    private final Target target;

    private CountOf(Target target) {
        this.target = target;
    }

    public static CountOf elementsMatching(Target target) {
        return new CountOf(target);
    }

    @Override
    public Integer answeredBy(Actor actor) {
        return target.resolveAllFor(actor).size();
    }
}
