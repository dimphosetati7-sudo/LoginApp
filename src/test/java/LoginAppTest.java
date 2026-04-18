
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */



/**
 *
 * @author Student
 */
@SupportedSourceVersion(SourceVersion.RELEASE_25)
public class  LoginAppTest {

        public LoginAppTest() {
        }
    }

public class LoginAppTest {

    Login login = new Login();

   // =========================
    // ASSERT EQUALS TESTS
    // =========================

    // Username correctly formatted
    @Test
    public void testUsernameCorrectlyFormatted() {
        login.registerUser("kyl_1", "Password1!", "+27838968976", "Kyle", "Smith");
        String result = login.returnLoginStatus("kyl_1", "Password1!");
        assertEquals("Welcome Kyle, Smith it is great to see you.", result);
    }

    // Username incorrectly formatted
    @Test
    public void testUsernameIncorrectlyFormatted() {
        String result = login.registerUser("kyle!!!!!!?", "Password1!", "+27838968976", "Kyle", "Smith");
        assertEquals(
            "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.",
            result
        );
    }

    // Password meets complexity
    @Test
    public void testPasswordMeetsComplexity() {
        String result = login.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");
        assertEquals("User successfully registered!", result);
    }

    // Password does NOT meet complexity
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        String result = login.registerUser("kyl_1", "password", "+27838968976", "Kyle", "Smith");
        assertEquals(
            "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
            result
        );
    }

    // Cell phone correctly formatted
    @Test
    public void testCellPhoneCorrectlyFormatted() {
        String result = login.registerUser("kyl_1", "Password1!", "+27838968976", "Kyle", "Smith");
        assertEquals("User successfully registered!", result);
    }

    // Cell phone incorrectly formatted
    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        String result = login.registerUser("kyl_1", "Password1!", "08966553", "Kyle", "Smith");
        assertEquals(
            "Cell phone number incorrectly formatted or does not contain international code.",
            result
        );
    }

    // =========================
    // ASSERT TRUE / FALSE TESTS
    // =========================

    // Login successful
    @Test
    public void testLoginSuccessful() {
        login.registerUser("kyl_1", "Password1!", "+27838968976", "Kyle", "Smith");
        assertTrue(login.loginUser("kyl_1", "Password1!"));
    }

    // Login failed
    @Test
    public void testLoginFailed() {
        login.registerUser("kyl_1", "Password1!", "+27838968976", "Kyle", "Smith");
        assertFalse(login.loginUser("kyl_1", "wrongPass"));
    }

    // Username correctly formatted (boolean)
    @Test
    public void testUsernameValidBoolean() {
        assertTrue(login.checkUserName("kyl_1"));
    }

    // Username incorrectly formatted (boolean)
    @Test
    public void testUsernameInvalidBoolean() {
        assertFalse(login.checkUserName("kyle!!!!"));
    }

    // Password meets complexity (boolean)
    @Test
    public void testPasswordValidBoolean() {
        assertTrue(login.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    // Password does NOT meet complexity (boolean)
    @Test
    public void testPasswordInvalidBoolean() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    // Cell phone correctly formatted (boolean)
    @Test
    public void testCellPhoneValidBoolean() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }

    // Cell phone incorrectly formatted (boolean)
    @Test
    public void testCellPhoneInvalidBoolean() {
        assertFalse(login.checkCellPhoneNumber("08966553"));
    }
}

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
}
