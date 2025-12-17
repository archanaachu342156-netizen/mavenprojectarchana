package com.mycompany.mavenprojectarchana;
public class LoginPage extends BasePage{
    private String usernameField="#uname";
    private String passwordField="#passwd";
    private String loginbutton="#login";
    public LoginPage(com.microsoft.playwright.Page page){
        super(page);
    }
    public void navigate(){
    page.navigate("http://127.0.0.1:5000/Login");
     }
     public void login(String username,String password){
         page.fill(usernameField,username);
         page.fill(passwordField,password);
         page.click(loginbutton);
     }
     public String getSuccessMessage(){
         return page.textContent("body");
     }
 }
    
