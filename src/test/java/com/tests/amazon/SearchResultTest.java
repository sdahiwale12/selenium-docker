package com.tests.amazon;

import com.pages.amazon.HomePage;
import com.pojo.amazondata;
import com.tests.AbstractTest;
import com.util.JsonUtil;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SearchResultTest extends AbstractTest {

    private amazondata testdata;

    @BeforeClass
    public void setParameter(){
       this.testdata =  JsonUtil.getTestData("src/test/resources/test-data/amazon/data.json", amazondata.class);
    }

    @Test
    public void dynamicresultTest(){

        HomePage homepage = new HomePage(driver);
        homepage.goTo("https://www.amazon.in/");
        Assert.assertTrue(homepage.isAt());
        homepage.verifyDynamicResult(testdata.keyword());

    }

}
