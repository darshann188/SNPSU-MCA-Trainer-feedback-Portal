package com.mca.MCA_Trainer_Feedback;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DownloadButtonTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:8085/all-feedback");
        Thread.sleep(1500);
        driver.findElement(By.linkText("Download Excel")).click();
        Thread.sleep(1500);
        System.out.println("Excel File Downloaded");
        driver.quit();
    }
}
