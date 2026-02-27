package com.pages.amazon;

import com.pages.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class HomePage extends AbstractPage {

    @FindBy(css="#nav-logo-sprites")
    private WebElement amazonlogo;

    @FindBy(xpath = "//input[@name= 'field-keywords']")
    private WebElement searchbox;

    @FindBy(xpath ="//div[@class = 'left-pane-results-container']/div[@role='row']")
    private List<WebElement> searchresults;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goTo(String url){
        this.driver.get(url);
    }

    @Override
    public boolean isAt() {
        this.wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#nav-logo-sprites")));
        return amazonlogo.isDisplayed();
    }

    public void verifyDynamicResult(String keyword){

       this.searchbox.clear();
       this.searchbox.sendKeys(keyword);

       wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//div[@class = 'left-pane-results-container']/div[@role='row']"), 0));
       if(searchresults.isEmpty()){
           throw new AssertionError("FAIL: No search suggestions appeared for keyword: '" + keyword + "'");
       }

        //Verify each result contains the keyword (case-insensitive)
        boolean allmatch = true;
        StringBuilder failedItems = new StringBuilder();


       for(int i=0; i < searchresults.size(); i++){
           String eachresult = searchresults.get(i).getText().trim();
           if(!eachresult.toLowerCase().contains(keyword.toLowerCase())){
               allmatch = false;
               failedItems.append("\n  [Row ").append(i + 1).append("] '").append(eachresult).append("'");
           }else{
               System.out.println("  PASS [Row " + (i + 1) + "]: '" + eachresult + "' contains keyword.");
           }
       }
        //Assert final result
        if(allmatch){
            System.out.println("\nTEST PASSED: All " + searchresults.size() + " result(s) contain the keyword '" + keyword + "'.");
        }else {
            throw new AssertionError(
                    "\nTEST FAILED: The following result(s) do NOT contain keyword '" + keyword + "':" + failedItems
            );
        }
    }

}





















