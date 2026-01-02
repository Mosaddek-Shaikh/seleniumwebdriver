package day21;

import org.openqa.selenium.chrome.ChromeDriver;

/*
 * Test Case
 * ----------
 * 1) Launch Browser (Chrome)
 * Open URL https://demo.opencart.com/
 * Validate Title should be "Your Store"
 * close browser
 */
public class FirstTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://stocktwits.com/symbol/QBTS");
		String act_title = driver.getTitle();
		if(act_title.equals("QBTS: D-Wave Quantum Inc Latest Stock Price, Analysis, News and Trading Ideas"))
		{
			System.out.println("Test Passed");
			driver.close();
		}
		else
		{
			System.out.println("Test Failed");
			driver.close();
		}
		System.out.println(act_title);
		
		
		
		
	}

}
