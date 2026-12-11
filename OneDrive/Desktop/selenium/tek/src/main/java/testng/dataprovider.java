 package testng;

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class dataprovider {

	    @DataProvider
	    public Object[][] data() {

	        Object[][] obj = new Object[4][2];

	        obj[0][0] = "Rakesh";
	        obj[0][1] = "123";

	        obj[1][0] = "Rahul";
	        obj[1][1] = "456";

	        obj[2][0] = "Ram";
	        obj[2][1] = "789";
	        
	        obj[3][0] = "Raju";
	        obj[3][1] = "143";

	        return obj;
	    }

	    @Test(dataProvider = "data")
	    public void login(String username, String password) {

	        System.out.println(username);
	        System.out.println(password);
	    }
	}

