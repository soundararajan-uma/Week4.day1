package week4.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnList {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 ChromeDriver driver=new ChromeDriver();
	        driver.get("https://www.amazon.com/");
	        driver.manage().window().maximize();
	       driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	        //to wait until the webelement gets loaded
	        Thread.sleep(2000);
	        //type mobile phone in the search bar and press enter
	        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile phones",Keys.ENTER);
	        //to find the prices of the mobile phone in the page
	        List<WebElement> elements=driver.findElements(By.xpath("//a[@aria-describedby='price-link']//span[@class='a-price-whole']"));
	       //to get the size of the list
	        int s=  elements.size();
	        System.out.println(s);
	        //to get the value of the first element
	     WebElement s1= elements.get(0);
	     String s2=s1.getText();
	     System.out.println(s2);
	     //initalaising the list to store the value of the mobile phones
	     List<Integer> price=new ArrayList<Integer>();
	     //initialising for each loop to get the value of each phone and storing it in the list
	     for(WebElement each:elements) {
	    	 String text=each.getText();
	    	String replaceAll = text.replaceAll(",","");
	         
	    	if(!replaceAll.isEmpty()) {
	    		int mob = Integer.parseInt(replaceAll);
	    		price.add(mob);
	     }
	   
	     }  
	     Collections.sort(price);
	   //printing the value in the list
	     System.out.println(price);  
	     System.out.println("The Lowest price is:"+ price.get(0));
	}
}

