public class LoginPage extends PageObject {

    @FindBy(id="email")
    WebElementFacade email;

    @FindBy(id="password")
    WebElementFacade password;

    @FindBy(tagName="button")
    WebElementFacade loginBtn;

    public void login(String user, String pass){
        email.type(user);
        password.type(pass);
        loginBtn.click();
    }
}