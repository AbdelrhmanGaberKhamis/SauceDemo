package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.util.Random;

public class UserApi {
    private static final String URL = "https://jsonplaceholder.typicode.com/users/";

    private final String firstName;
    private final String lastName;
    private final String zipCode;

    public UserApi() {

        int userId = new Random().nextInt(10) + 1;
        System.out.println("Checkout user id: " + userId);
        JsonPath user = RestAssured.get(URL + userId).jsonPath();
        firstName = user.getString("name").split(" ", 2)[0];
        lastName = user.getString("name").split(" ", 2)[1];
        zipCode = user.getString("address.zipcode");


    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getZipCode() {
        return zipCode;
    }

}

