package com.qsp.assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Cricbuzz {
	
	

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // optional: implicit wait
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        String url = "https://www.cricbuzz.com/live-cricket-scorecard/18147/kkr-vs-rcb-27th-match-indian-premier-league-2017";
	        driver.get(url);

	        // Wait for page load etc. (you could add explicit waits as needed)

	        System.out.println("RCB Batting Scorecard:");
	        System.out.println("--------------------------------------------------");
	        System.out.printf("%-25s %-5s %-5s %-5s %-5s%n", "Batsman", "R", "B", "4s", "6s", "SR");

	        // 1. Independent XPath: locate all RCB batsman name cells in that innings table
	        //    We first need to find the RCB innings section.
	        //    On Cricbuzz scorecard page, there are two innings blocks. We have to find the block for “Royal Challengers Bangalore Innings”
	        //    Then inside that block, we find the batsmen rows.

	        // Independent XPath to select the “Royal Challengers Bangalore Innings” table element
	        WebElement rcbInningsTable = driver.findElement(By.xpath(
	                "//div[contains(., 'Royal Challengers Bangalore Innings')]/following-sibling::div[contains(@class, 'cb-col cb-col-100 cb-ltst-wgt-hdr')]"
	        ));

	        // Within that innings table, get all the row elements corresponding to batsmen
	        // We assume each batsman’s name is inside an element like <a> or <span> inside that table.
	        List<WebElement> batsmanNameElements = rcbInningsTable.findElements(By.xpath(
	                ".//div[contains(@class,'cb-col') and contains(@class,'cb-col-27')]/a"
	        ));
	        // Note: the classes and structure might differ; adjust accordingly after inspecting HTML.

	        for (WebElement nameElem : batsmanNameElements) {
	            String batsman = nameElem.getText().trim();
	            if (batsman.isEmpty()) {
	                continue;  // skip blanks or headers
	            }

	            // Dependent XPaths: relative to nameElem, find the sibling stats
	            // nameElem is inside a div in a row. We go up to the row, then to sibling columns
	            String runs   = nameElem.findElement(By.xpath("./ancestor::div[contains(@class,'cb-col')]/following-sibling::div[1]")).getText().trim();
	            String balls  = nameElem.findElement(By.xpath("./ancestor::div[contains(@class,'cb-col')]/following-sibling::div[2]")).getText().trim();
	            String fours  = nameElem.findElement(By.xpath("./ancestor::div[contains(@class,'cb-col')]/following-sibling::div[3]")).getText().trim();
	            String sixes  = nameElem.findElement(By.xpath("./ancestor::div[contains(@class,'cb-col')]/following-sibling::div[4]")).getText().trim();
	            String sr     = nameElem.findElement(By.xpath("./ancestor::div[contains(@class,'cb-col')]/following-sibling::div[5]")).getText().trim();

	            System.out.printf("%-25s %-5s %-5s %-5s %-5s %-5s%n",
	                    batsman, runs, balls, fours, sixes, sr);
	        }
	        driver.quit();
	    }
}