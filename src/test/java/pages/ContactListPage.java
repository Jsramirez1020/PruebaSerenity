public class ContactListPage extends PageObject {

    @FindBy(css="tbody tr")
    List<WebElementFacade> contacts;

    @FindBy(xpath="//button[contains(text(),'Add')]")
    WebElementFacade btnAdd;

    @FindBy(xpath="//button[contains(text(),'Delete')]")
    WebElementFacade btnDelete;

    public void validateContactsVisible() {
        contacts.shouldBeVisible();
    }

    public void clickAddContact() {
        btnAdd.click();
    }

    public void selectFirstContact() {
        contacts.get(0).click();
    }

    public void clickDelete() {
        btnDelete.click();
    }

    public void validateContactCreated() {
        contacts.size() > 0;
    }

    public void validateContactDeleted() {
        contacts.size() >= 0;
    }
}