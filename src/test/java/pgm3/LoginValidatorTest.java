package pgm3;

import org.testng.Assert;
import org.testng.annotations.*;

public class LoginValidatorTest {
	
	@Test public void testPass() {Assert.assertEquals(LoginValidator.validate("admin", "admin123"), "Login Successful");}
	@Test public void testFail() {Assert.assertEquals(LoginValidator.validate("admn", "admin23"), "Login Failed");}
	@Test public void testInvalid() {Assert.assertEquals(LoginValidator.validate(null, null), "invalid");}
	@Test public void testNullUsername()  { Assert.assertEquals(LoginValidator.validate(null,    "admin123"),  "invalid");    }
    @Test public void testNullPassword()  { Assert.assertEquals(LoginValidator.validate("admin", null),"invalid");    }
	
	

}
