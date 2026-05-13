import org.openqa.selenium.By;

public class hrmAdminPage {

    // 1. Admin menu
    By adminMenu =
            By.xpath("//span[text()='Admin']");

    // 2. PIM menu
    By pimMenu =
            By.xpath("//span[text()='PIM']");

    // 3. Leave menu
    By leaveMenu =
            By.xpath("//span[text()='Leave']");

    // 4. Username textbox
    By usernameTextbox =
            By.xpath("//label[text()='Username']/following::input[1]");

    // 5. User Role dropdown
    By userRoleDropdown =
            By.xpath("//label[text()='User Role']/following::div[@tabindex='0'][1]");

    // 6. Admin sidebar menu
    By adminSidebarMenu =
            By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and text()='Admin']");

    // 7. ESS option
    By essOption =
            By.xpath("//div[@class='oxd-select-text-input' and text()='ESS']");

    // 8. Employee Name textbox
    By employeeNameTextbox =
            By.xpath("//input[@placeholder='Type for hints...']");

    // 9. Reset button
    By resetButton =
            By.xpath("//button[normalize-space()='Reset']");

    // 10. Search button
    By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    // 11. User Management tab
    By userManagementTab =
            By.xpath("//span[contains(@class,'oxd-topbar-body-nav-tab-item') and contains(.,'User Management')]");

    // 12. Employee name in table
    By employeeNameInTable =
            By.xpath("//div[text()='FMLName13']");

    // 13. Third row - third cell
    By thirdRowThirdCell =
            By.xpath("(//div[@role='row'][.//div[@class='oxd-table-cell-actions']])[3]//div[@role='cell'][3]//div");

    // 14. First edit button
    By firstEditButton =
            By.xpath("(//div[@class='oxd-table-cell-actions'])[1]//button[1]");

    // 15. First delete button
    By firstDeleteButton =
            By.xpath("(//div[@class='oxd-table-cell-actions'])[1]//button[2]");

    // 16. User Role column
    By userRoleColumn =
            By.xpath("//div[text()='User Role']");

    // 17. Employee Name column
    By employeeNameColumn =
            By.xpath("//div[text()='Employee Name']");

    // 18. Admin/User Management breadcrumb
    By adminUserManagementBreadcrumb =
            By.xpath("//div[@class='oxd-topbar-header-title']//span");

    // 19. Sidebar collapse button
    By sidebarCollapseButton =
            By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']");

    // 20. Collapse filter icon
    By collapseFilterIcon =
            By.xpath("//i[contains(@class,'bi-caret-up-fill')]");

    // 21. Add button
    By addButton =
            By.xpath("//button[normalize-space()='Add']");
}
