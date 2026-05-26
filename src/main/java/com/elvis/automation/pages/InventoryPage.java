package com.elvis.automation.pages;

import com.microsoft.playwright.Page;

public class InventoryPage {

    private Page page;

    public InventoryPage(Page page) {
        this.page = page;
    }

    public void adicionarProduto() {
        page.click(".inventory_item button");
    }

    public void abrirCarrinho() {
        page.click(".shopping_cart_link");
    }
}

