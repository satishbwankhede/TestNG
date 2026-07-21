package TestNG_Demo;

import org.testng.annotations.Test;

public class TestAnnotetions {
  @Test (priority=1)
  public void TC1() {
	  System.out.println("TC-1 Executed");
  }
  
  
  @Test (priority=3)
  public void TC2() {
	  System.out.println("TC-2 Executed");
  }
  
  
  @Test (priority=2)
  public void TC3() {
	  System.out.println("TC-3 Executed");
  }
  
  
  @Test (priority=6)
  public void TC4() {
	  System.out.println("TC-4 Executed");
  }
  
  @Test (priority=4)
  public void TC5() {
	  System.out.println("TC-5 Executed");
  }
  
  @Test (priority=5)
  public void TC6() {
	  System.out.println("TC-6 Executed");
  }
}
