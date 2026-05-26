package com.elvis.automation.pages;

import com.microsoft.playwright.Page;
import static org.junit.jupiter.api.Assertions.*;

public class CartPage {

    private Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public void validarProduto() {
        String produto = page.textContent(".inventory_item_name");
        assertTrue(produto.contains("Sauce"));
    }
}
