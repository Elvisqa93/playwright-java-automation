package com.elvis.automation.tests;

import com.elvis.automation.base.BaseTest;
import com.elvis.automation.pages.*;
import org.junit.jupiter.api.Test;

public class PurchaseTest extends BaseTest {


    @Test
    public void deveRealizarCompra() {

        System.out.println("Iniciando teste...");

        LoginPage login = new LoginPage(page);
        InventoryPage inventory = new InventoryPage(page);
        CartPage cart = new CartPage(page);

        System.out.println("Acessando site...");
        login.acessarSite();

        System.out.println("Realizando login...");

        String usuario = "standard_user";
        String senha = "secret_sauce";

    }
}