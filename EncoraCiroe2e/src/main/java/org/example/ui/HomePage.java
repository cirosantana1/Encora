package org.example.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("https://parabank.parasoft.com/parabank/index.htm")

public class HomePage extends PageObject{

    private HomePage(){}

    public static final Target LINK_REGISTER = Target.the("link register")
            .located(By.linkText("Register"));

    public static final Target CUSTOMER_FORM = Target.the("customer form")
            .located(By.cssSelector("#customerForm"));
    public static final Target FIRST_NAME = Target.the("first name")
            .located(By.name("customer.firstName"));
    public static final Target LAST_NAME = Target.the("last name")
            .located(By.name("customer.lastName"));
    public static final Target ADDRESS = Target.the("address")
            .located(By.name("customer.address.street"));
    public static final Target CITY = Target.the("city")
            .located(By.name("customer.address.city"));
    public static final Target STATE = Target.the("state")
            .located(By.name("customer.address.state"));
    public static final Target ZIP_CODE = Target.the("zip code")
            .located(By.name("customer.address.zipCode"));
    public static final Target PHONE_NUMBER = Target.the("phone number")
            .located(By.name("customer.phoneNumber"));
    public static final Target SNN = Target.the("ssn")
            .located(By.name("customer.ssn"));

    public static final Target USER_NAME = Target.the("user name")
            .located(By.xpath("//input[@id='customer.username']"));
    public static final Target PASSWORD = Target.the("password")
            .located(By.xpath("//input[@id='customer.password']"));
    public static final Target REPEATED_PASSWORD = Target.the("repeated password")
            .located(By.xpath("//input[@id='repeatedPassword']"));
    public static final Target BTN_REGISTER = Target.the("button register")
            .located(By.xpath("//input[@value='Register']"));

    public static final Target WELCOME = Target.the("welcome")
            .located(By.cssSelector("#rightPanel h1.title"));
    public static final Target LBL_ACCOUNT_CREATE = Target.the("account create")
            .located(By.cssSelector("#rightPanel p"));
    public static final Target OVERVIEW = Target.the("overview")
            .located(By.cssSelector("#overviewAccountsApp"));

    public static final Target LINK_LOGOUT = Target.the("link log out")
            .located(By.linkText("Log Out"));

    public static final Target LOGIN_USER_NAME = Target.the("user name login")
            .located(By.xpath("//input[@name='username']"));
    public static final Target LOGIN_PASSWORD = Target.the("user name login")
            .located(By.xpath("//input[@name='password']"));
    public static final Target BTN_LOGIN = Target.the("button login")
            .located(By.xpath("//input[@value='Log In']"));


}
