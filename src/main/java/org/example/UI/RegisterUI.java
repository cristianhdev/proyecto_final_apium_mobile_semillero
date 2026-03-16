package org.example.UI;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class RegisterUI {

    public static final Target InputName = Target.the("Input Name").located(By.xpath("(//android.widget.EditText)[1]"));

    public static final Target InputAddress = Target.the("Input Address").located(By.xpath("(//android.widget.EditText)[2]"));

    public static final Target InputEmail = Target.the("Input Email").located(By.xpath("(//android.widget.EditText)[3]"));

    public static final Target InputMobileNumber = Target.the("Input Mobile Number").located(By.xpath("(//android.widget.EditText)[4]"));

    public static final Target InputPassword = Target.the("Input Password").located(By.xpath("(//android.widget.EditText)[5]"));

    public static final Target InputRePassword = Target.the("Input  Re-Password").located(By.xpath("(//android.widget.EditText)[6]"));

    public static final Target BtnSubmitAccount = Target.the("Botton submit").located(By.id("com.sourcey.materialloginexample:id/btn_signup"));

}
