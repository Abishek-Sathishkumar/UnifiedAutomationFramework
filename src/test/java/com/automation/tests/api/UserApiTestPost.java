package com.automation.tests.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserApiTestPost {
    @Test(groups = "api")
    public void createUserPostApiTest()
    {
        String requestBody = """
                {
                    "name":"Abishek",
                    "username":"abishek_s",
                    "email":"abishek@test.com"
                } 
                """;
        //Send post request
        Response response=
                RestAssured
                        .given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("https://jsonplaceholder.typicode.com/users")
                        .then()
                        .extract()
                        .response();

        //Validate status code
        Assert.assertEquals(response.getStatusCode(),201);
        Assert.assertEquals(response.jsonPath().getString("name"),"Abishek");
        Assert.assertEquals(response.jsonPath().getString("username"),"abishek_s");
        Assert.assertEquals(response.jsonPath().getString("email"),"abishek@test.com");
        Assert.assertNotNull(response.jsonPath().getString("id"));

        System.out.println("Created ID :" + response.jsonPath().getString("id"));
    }






}
