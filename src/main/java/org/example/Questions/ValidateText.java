package org.example.Questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ValidateText implements Question<String> {

    private Target element;


    public ValidateText(Target element){
        this.element = element;
    }

    public static  ValidateText withText(Target element){
        return new ValidateText(element);
    }

    @Override
    public String answeredBy(Actor actor) {
        return element.resolveFor(actor).getText();
    }
}
