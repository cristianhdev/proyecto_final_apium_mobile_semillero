package org.example.UI;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class LoginUI {


    public static final Target Lbl_link_register = Target.the("label link register").located(By.id("com.sourcey.materialloginexample:id/link_signup"));

    public static final Target InputEmailLogin = Target.the("Input Email login").located(By.xpath("//android.widget.EditText[@resource-id='com.sourcey.materialloginexample:id/input_email']"));

    public static final Target InputPasswordLogin = Target.the("Input Password login").located(By.xpath("//android.widget.EditText[@resource-id='com.sourcey.materialloginexample:id/input_password']"));

    public static final Target BtnLogin = Target.the("Button login").located(By.id("com.sourcey.materialloginexample:id/btn_login"));


}
