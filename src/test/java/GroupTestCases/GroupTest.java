package GroupTestCases;

import org.testng.annotations.Test;

public class GroupTest {
	@Test (groups= {"Sanity"})
	  public void TC1() {
		  System.out.println("TC-1 Executed");
	  }
	  
	  
	  @Test (groups= {"Smoke"})
	  public void TC2() {
		  System.out.println("TC-2 Executed");
	  }
	  
	  
	  @Test (groups= {"Retesting"})
	  public void TC3() {
		  System.out.println("TC-3 Executed");
	  }
	  
	  
	  @Test (groups= {"Sanity", "Smoke"})
	  public void TC4() {
		  System.out.println("TC-4 Executed");
	  }
	  
	  @Test (groups= {"Sanity", "Retesting"})
	  public void TC5() {
		  System.out.println("TC-5 Executed");
	  }
	  
	  @Test (groups= {"Sanity", "Smoke","Retesting"})
	  public void TC6() {
		  System.out.println("TC-6 Executed");
	  }
}
