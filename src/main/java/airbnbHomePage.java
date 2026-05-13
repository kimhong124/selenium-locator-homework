import org.openqa.selenium.By;

public class airbnbHomePage {

    // 1. CyberSoft logo text
    By cyberSoftLogo =
            By.xpath("//span[text()='CyberSoft']");

    // 2. Home menu
    By homeMenu =
            By.xpath("//a[text()='Home']");

    // 3. About menu
    By aboutMenu =
            By.xpath("//a[text()='About']");

    // 4. User menu button
    By userMenuButton =
            By.xpath("//button[@id='user-menu-button']");

    // 5. Location search area
    By locationSearchBox =
            By.xpath("//div[contains(@class,'col-span-3') and contains(@class,'cursor-pointer') and .//p[normalize-space()='Địa điểm']]");

    // 6. Date picker area
    By datePicker =
            By.xpath("//div[contains(@class,'col-span-4') and contains(@class,'cursor-pointer')]");

    // 7. Add guest text
    By addGuestText =
            By.xpath("//p[normalize-space()='Thêm khách']");

    // 8. Increase guest button
    By increaseGuestButton =
            By.xpath("//div[text()='1']/following::button[1]");

    // 9. Decrease guest button
    By decreaseGuestButton =
            By.xpath("//div[text()='1']/preceding::button[1]");

    // 10. Hồ Chí Minh location card
    By hoChiMinhCard =
            By.xpath("//a[.//h2[text()='Hồ Chí Minh']]");

    // 11. Cần Thơ location title
    By canThoTitle =
            By.xpath("//h2[text()='Cần Thơ']");

    // 12. Loại nơi ở button
    By placeTypeButton =
            By.xpath("//button[normalize-space()='Loại nơi ở']");

    // 13. Giá button
    By priceButton =
            By.xpath("//button[normalize-space()='Giá']");

    // 14. Travel time text
    By nhaTrangTravelTime =
            By.xpath("//p[normalize-space()='6.5 giờ lái xe']");
}