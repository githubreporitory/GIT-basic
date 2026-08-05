package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void launchBrowser() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/");

        System.out.println("Title page: " + driver.getTitle());
        
        //after git pull
        
        System.out.println("new chamge by uk guys");

        driver.quit();
    }
}