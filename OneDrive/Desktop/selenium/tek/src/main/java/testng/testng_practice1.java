package testng;

import org.testng.annotations.Test;

public class testng_practice1 {

 	@Test(priority=-1)
 	public void b(){
		System.out.println("priortity 1");
	}
	@Test
 	public void a() {
		System.out.println("priority 2");
	}
	@Test
 	public void c() {
		System.out.println("priority 3");
	}
}
