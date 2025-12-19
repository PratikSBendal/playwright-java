package pages;

import com.microsoft.playwright.Page;

import base.BasePageComp;

public class LoginPage extends BasePageComp {
private Page page;

//locatore

private final String userName = "input[name='username']";
private final String passWord = "input[name='password']";
private final String loginbutton = "button[type='submit']";

public LoginPage(Page page)
{
	super(page);
}

public void login(String username, String password)

{
	fill(userName, username);
	fill(passWord, password);
	click(loginbutton);
}
}
