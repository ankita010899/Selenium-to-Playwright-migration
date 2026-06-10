package org.example.playwright.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class SearchResultsPage {

    private final Page page;

    public SearchResultsPage(Page page) {
        this.page = page;
    }

    public void openFirstBookNowResult() {
        PlaywrightAssertions.assertThat(page.getByText("Book Now").first()).isVisible();
        page.getByText("Book Now").first().click();
    }

    public void openFirstEconomyBookNow() {
        PlaywrightAssertions.assertThat(page.locator("(//a[contains(text(),'Book Now')])[1]")).isVisible();
        page.locator("(//a[contains(text(),'Book Now')])[1]").click();
    }
}
