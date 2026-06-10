package org.example.playwright.data;

import java.util.Properties;
import org.example.playwright.util.TestDataProperties;
import lombok.Getter;

@Getter
public class PassengerData {

    private final String title;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String mobileNumber;

    public PassengerData(String title, String firstName, String lastName, String email, String mobile) {
        this.title = title;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobileNumber = mobile;
    }

    public static PassengerData validAdult() {
        return fromProperties(TestDataProperties.load());
    }

    public static PassengerData fromProperties(Properties properties) {
        return new PassengerData(
                TestDataProperties.getProp(properties, "passenger.title"),
                TestDataProperties.getProp(properties, "passenger.firstName"),
                TestDataProperties.getProp(properties, "passenger.lastName"),
                TestDataProperties.getProp(properties, "passenger.email"),
                TestDataProperties.getProp(properties, "passenger.mobileNumber")
        );
    }

}
