package org.example.playwright.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.example.playwright.data.PassengerData;

public class PassengerDetailsPage {

    private final Page page;

    public PassengerDetailsPage(Page page) {
        this.page = page;
    }

    public void enableInsurance() {
        PlaywrightAssertions.assertThat(page.locator(".insurencediv.ng-star-inserted")).isVisible();
        page.locator(".insurencediv.ng-star-inserted").check();
    }

    public void fillPassengerDetails(PassengerData passengerData) {
        page.locator("#titleAdult0").selectOption(passengerData.getTitle());
        page.getByPlaceholder("Enter First Name").fill(passengerData.getFirstName());
        page.getByPlaceholder("Enter Last Name").fill(passengerData.getLastName());
        page.getByPlaceholder("Enter Email Address").fill(passengerData.getEmail());
        page.getByPlaceholder("Enter Mobile no.").fill(passengerData.getMobileNumber());
    }

    public void continueBooking() {
        PlaywrightAssertions.assertThat(page.getByText("Continue Booking")).isVisible();
        page.getByText("Continue Booking").click();
    }

    public void continueBookingToPayment() {
        continueBooking();
    }

    public void shouldBeReadyForPayment() {
        PlaywrightAssertions.assertThat(page.getByText("PaymentMode")).isVisible();
    }
}
