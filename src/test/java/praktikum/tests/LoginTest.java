package praktikum.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.pages.*;
import praktikum.util.UserHelper;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {
    private UserHelper user;

    @Before
    public void createUser() {
        user = new UserHelper();
        UserHelper.register(user);
    }

    @After
    public void cleanup() {
        UserHelper.delete(user);
    }

    private void loginOnForm() {
        new LoginPage(driver).fillAndSubmit(user.email, user.password);
    }

    @Test
    public void loginViaMainButton() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        loginOnForm();
        assertTrue(main.isLoggedIn());
    }

    @Test
    public void loginViaPersonalCabinet() {
        MainPage main = new MainPage(driver);
        main.clickPersonalCabinet();
        loginOnForm();
        assertTrue(main.isLoggedIn());
    }

    @Test
    public void loginViaRegisterFormLink() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        LoginPage login = new LoginPage(driver);
        login.clickRegisterLink();
        new RegisterPage(driver).clickLoginLink();
        loginOnForm();
        assertTrue(main.isLoggedIn());
    }

    @Test
    public void loginViaForgotPasswordFormLink() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        LoginPage login = new LoginPage(driver);
        login.clickForgotPassword();
        new ForgotPasswordPage(driver).clickLoginLink();
        loginOnForm();
        assertTrue(main.isLoggedIn());
    }
}