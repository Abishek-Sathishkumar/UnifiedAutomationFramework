package com.automation.tests.dB;

import com.automation.utils.DBUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.ResultSet;

public class UserDbTest {

    @Test(groups = "db")
    public void verifyUserExistenceInDB() throws Exception
    {
        String query = "SELECT name, email FROM users WHERE name='Abishek'";
        ResultSet rs = DBUtils.executeQuery(query);
        Assert.assertTrue(rs.next(),"No record Found in DB");
        Assert.assertEquals(rs.getString("name"),"Abishek");
        Assert.assertEquals(rs.getString("email"),"abishek@test.com");

        System.out.println("DB Test Passed for this user : " + rs.getString("name"));
    }
}
