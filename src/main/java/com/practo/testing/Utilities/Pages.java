package com.practo.testing.Utilities;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.practo.testing.Pages.DoctorProfile;
import com.practo.testing.Pages.FindDoctor;
import com.practo.testing.Pages.HomePage;
import com.practo.testing.Pages.loginPage;


public class Pages {

    public static loginPage lp;
    public static HomePage hp;
    public static FindDoctor fd;
    public static DoctorProfile dp;

    public static void loadAllPages(WebDriver driver) {
        lp = PageFactory.initElements(driver, loginPage.class);
        hp = PageFactory.initElements(driver, HomePage.class);
        fd = PageFactory.initElements(driver, FindDoctor.class);
        dp = PageFactory.initElements(driver, DoctorProfile.class);
        
    }
}
