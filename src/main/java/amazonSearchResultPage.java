import org.openqa.selenium.By;

public class amazonSearchResultPage {

    // 1. Samba shoe image
    By sambaShoeImage =
            By.xpath("//img[@alt='adidas Unisex Adult Samba Indoor Shoe']");

    // 2. Tracksuit list price
    By tracksuitListPrice =
            By.xpath("//a[contains(@href,'Tracksuit')]//span[text()='$75.00']");

    // 3. Samba product price
    By sambaPrice =
            By.xpath("//a[contains(@href,'Samba')]//span[@class='a-price']");

    // 4. Search textbox
    By searchTextbox =
            By.xpath("//input[@id='twotabsearchtextbox']");

    // 5. Cart button
    By cartButton =
            By.xpath("//a[@id='nav-cart']");

    // 6. Men's shoe size 7 button
    By mensShoeSize7Button =
            By.xpath("//div[@id='p_n_pt_nav_size_men_shoe-title']/following::button[@aria-label='7'][1]");

    // 7. Samba product title
    By sambaProductTitle =
            By.xpath("//h2[@aria-label='Unisex Adult Samba Indoor Shoe']");

    // 8. Delivery message
    By deliveryMessage =
            By.xpath("//div[contains(@class,'udm-primary-delivery-message')]//div[contains(text(),'$40.63 delivery')]");

    // 9. Adidas brand text
    By adidasBrand =
            By.xpath("//a[.//h2[@aria-label='Unisex Adult Samba Indoor Shoe']]//preceding-sibling::div//span[text()='adidas']");

    // 10. Men checkbox
    By menCheckbox =
            By.xpath("//span[normalize-space()='Men']/preceding-sibling::div//label");

    // 11. Search result text
    By searchResultText =
            By.xpath("//span[contains(text(),'results for')]");
}