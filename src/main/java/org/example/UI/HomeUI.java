package org.example.UI;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;



public class HomeUI {

    public static final Target LBL_WELLCOME = Target.the("Label de Bienvenida").located(By.xpath("//android.widget.TextView[@text='Hello world!']"));

    public static final Target BTN_ALET_OK= Target.the("Button popup").located(By.id("android:id/button1"));
}
