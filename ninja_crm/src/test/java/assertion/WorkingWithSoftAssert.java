package assertion;

import org.testng.asserts.SoftAssert;

public class WorkingWithSoftAssert {
	boolean a = true;
	boolean b = false;
	String x = "a";
	String y = "b";
	String z = "c";
	Object obj1 = null;
	Object obj2 = new Object();
	
	SoftAssert sa= new SoftAssert();
	sa.assertTrue(b);
	sa.assertFalse(a);
	
	


}
