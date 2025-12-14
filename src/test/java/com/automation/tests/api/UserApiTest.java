package com.automation.tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class UserApiTest {

    @Test(groups = "api")
    public void getUsersApiList(){
        //RestAssured.baseURI="https://reqres.in";

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("https://jsonplaceholder.typicode.com/users")
                        .then()
                        .extract().response();
        Assert.assertEquals(response.getStatusCode(),200);
        //JSON Validation
        List<String> emails = response.jsonPath().getList("email");
        Assert.assertTrue(emails.size()>0,"List is Empty");
        Assert.assertTrue(emails.get(0).contains("@"),"Invalid email address");

        //Assert.assertTrue(response.asString().contains("email"));

        //System.out.println(response.asString());
        System.out.println("First Email Address"+emails.getFirst());
    }
}
