package org.example.playwright.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class HomePage {

    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void shouldBeReady() {
        PlaywrightAssertions.assertThat(page.locator("#ddate")).isVisible();
    }

    public void searchFlights() {
        page.locator("input.srchBtnSe").click();
    }
}
