/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sweproject1;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import sweproject1.LoginForm;
import static org.junit.Assert.*;

/**
 *
 * @author Abo Zezo
 */
public class LoginFormTest {
    
    public LoginFormTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }
 

    /**
     * Test of Check_Login method, of class LoginForm.
     */
    @Test
    public void testCheck_Login() {
        System.out.println("Check_Login");
        String username = "ali55";
        String password = "12345";
        LoginForm instance = new LoginForm();
        boolean expResult = true;
        boolean result = instance.Check_Login(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @Test
    public void testCheck_Login1() {
        System.out.println("Check_Login1");
        String username = "moah235";
        String password = "1236";
        LoginForm instance = new LoginForm();
        boolean expResult = false;
        boolean result = instance.Check_Login(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @Test
    public void testCheck_Login2() {
        System.out.println("Check_Login2");
        String username = "mohamed";
        String password = "123456789";
        LoginForm instance = new LoginForm();
        boolean expResult = true;
        boolean result = instance.Check_Login(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    

    /**
     * Test of main method, of class LoginForm.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        LoginForm.main(args);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
}
