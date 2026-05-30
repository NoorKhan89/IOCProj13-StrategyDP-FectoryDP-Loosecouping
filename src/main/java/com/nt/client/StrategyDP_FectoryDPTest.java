package com.nt.client;


import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.sbeans.Flipkart;

/**
 * Hello world!
 */
public class StrategyDP_FectoryDPTest {
    public static void main(String[] args) 
    {

    	//create IOC Container
      // FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/main/java/com/nt/cfgs/applicationContext.xml");
    	//get the target  Spring bean class
    	ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nt/cfgs/applicationContext.xml");
    	
    	
    	Flipkart fpkt =ctx.getBean("fpkt",Flipkart.class);
    	
    	String resultMsg = fpkt.Shoping (new String[]{"kurta","Paejamma ", "Pathani"," Sumrah","Mishwak","Haleem"},
    									new double [] {2000.0,3000.0,500.0,200.0,150.0,150.0});
    	System.out.println(resultMsg);
    	
    	ctx.close();
    	
    }
}
	