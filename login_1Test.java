package sweproject1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Login1Test {

    @Test
    public void testFormInitialization() {
        assertDoesNotThrow(() -> {
            login_1 form = new login_1();
            assertNotNull(form, "Form should be created");
            assertFalse(form.isVisible(), "Form should not be visible by default");
        });
    }

    @Test
    public void testSuccessfulLogin() {
        login_1 form = new login_1();
        
        // Set valid credentials
        form.UsenameField.setText("admin");
        form.PasswordField.setText("123456");
        
        // Trigger login button click
        assertDoesNotThrow(() -> {
            form.loginbutton.doClick();
            assertFalse(form.isVisible(), "Form should hide after successful login");
        });
    }

    @Test
    public void testFailedLogin() {
        login_1 form = new login_1();
        
        // Set invalid credentials
        form.UsenameField.setText("wrong");
        form.PasswordField.setText("password");
        
        assertDoesNotThrow(() -> {
            form.loginbutton.doClick();
            assertTrue(form.isVisible(), "Form should remain visible after failed login");
    }
    
}
}
