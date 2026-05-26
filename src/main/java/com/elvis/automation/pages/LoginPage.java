package com.elvis.automation.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void acessarSite() {
        page.navigate("https://www.saucedemo.com/");
    }


    public void preencherUsuario(String usuario) {
        page.fill("#user-name", usuario);
    }

    public void preencherSenha(String senha) {
        page.fill("#password", senha);
    }

    public void clicarLogin() {
        page.click("#login-button");
    }


}
