package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtility;

public class LoginPage 
{
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	    PageFactory.initElements(driver,this);	
	}
	
	@FindAll({@FindBy(id="username"),@FindBy(name="username")})
	private WebElement UserNameTF;
	
	@FindBy(id="inputPassword")
	private WebElement PasswordTF;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement SignInBtn;
	
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUserNameTF() {
		return UserNameTF;
	}

	public WebElement getPasswordTF() {
		return PasswordTF;
	}

	public WebElement getSignInTF() {
		return SignInBtn;
	}
	
	public void login(String url,String username,String password)
	{
		WebDriverUtility wutil = new WebDriverUtility();
		driver.manage().window().maximize();
		wutil.waitForPagetoLoad(driver);
		driver.get(url);
		LoginPage lp = new LoginPage(driver);
		lp.getUserNameTF().sendKeys(username);
		lp.getPasswordTF().sendKeys(password);
	}
	
}
