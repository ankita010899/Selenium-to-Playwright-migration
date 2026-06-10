package org.example.playwright;

import org.example.playwright.data.PassengerData;
import org.example.playwright.pages.HomePage;
import org.example.playwright.pages.PassengerDetailsPage;
import org.example.playwright.pages.SearchResultsPage;
import org.testng.annotations.Test;

public class MyTest extends BasePlaywrightTest {

    @Test
    public void endToEndFlightBooking() {
        HomePage homePage = new HomePage(page);
        SearchResultsPage searchResultsPage = new SearchResultsPage(page);
        PassengerDetailsPage passengerDetailsPage = new PassengerDetailsPage(page);

        homePage.shouldBeReady();
        homePage.searchFlights();

        searchResultsPage.openFirstBookNowResult();
        searchResultsPage.openFirstEconomyBookNow();

        passengerDetailsPage.enableInsurance();
        passengerDetailsPage.fillPassengerDetails(PassengerData.fromProperties(testData));
        passengerDetailsPage.continueBookingToPayment();

        passengerDetailsPage.shouldBeReadyForPayment();
    }
}
