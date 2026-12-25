package praktikum.tests;

import org.junit.After;
import org.junit.Test;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;
import praktikum.util.UserHelper;

import static org.junit.Assert.assertTrue;

public class RegisterTest extends BaseTest {
    private final UserHelper user = new UserHelper();

    @After
    public void cleanup() {
        UserHelper.delete(user);
    }

    private RegisterPage openRegisterPage() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        LoginPage login = new LoginPage(driver);
        login.clickRegisterLink();
        return new RegisterPage(driver);
    }

    @Test
    public void successfulRegistration() {
        RegisterPage register = openRegisterPage();
        register.fillAndSubmit(user.name, user.email, user.password);
        assertTrue(new LoginPage(driver).isLoginFormVisible());
    }

    @Test
    public void tooShortPasswordShowsError() {
        RegisterPage register = openRegisterPage();
        register.fillAndSubmit(user.name, user.email, "12345");
        assertTrue(register.isPasswordErrorVisible());
    }
}