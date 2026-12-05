package tests;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APITest {

    @Test(description = "API testing")
    public void e2eAPITest(){

        HashMap<Object,Object> loginPayload = new HashMap<>();
        loginPayload.put(
                "email", "soma@eve.com");
        loginPayload.put("password", "Password1!");


        Playwright playwright = Playwright.create();
        APIRequestContext apiReq = playwright.request().newContext();
        APIResponse response = apiReq.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(loginPayload));
        Assert.assertTrue(response.ok());
        System.out.println(response.text());

        String token = JsonPath.read(response.text(),"$.token");
        System.out.println(token);

//        ////////Create Event
        HashMap<Object, Object> createEve = new HashMap<>();
        createEve.put("title", "Tech Summit 2026-1");
        createEve.put("description", "A premier technology conference.");
        createEve.put("category", "Conference");
        createEve.put("venue", "Bangalore International Centre");
        createEve.put("city", "Bangalore");
        createEve.put("eventDate", "2026-06-15T09:00:00.000Z");
        createEve.put("price", "1500");
        createEve.put("totalSeats", "500");
        createEve.put("imageUrl","https://example.com/banner.jpg");


        APIResponse createEveResposnse = apiReq.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization","Bearer "+token)
                        .setData(createEve));
        Assert.assertTrue(createEveResposnse.ok(),"Create Eve API is success");
        int eveId = JsonPath.read(createEveResposnse.text(),"$.data.id");
        System.out.println("eve id"+eveId);

        //////////////////////////////get event
        APIResponse retrieveEvent= apiReq.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam("page","1").setQueryParam("limit","12")
                        .setHeader("Authorization","Berar "+token));
       Assert.assertTrue(retrieveEvent.ok());
        List<Integer> allEveId = JsonPath.read(retrieveEvent.text(),"$.data[*].id");
        System.out.println(allEveId);
        Assert.assertTrue(allEveId.contains(eveId),"current eve created");

        //////////////////////////////////delete event
        APIResponse delRes = apiReq.delete("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization","Berar "+token));
        Assert.assertTrue(delRes.ok());

        ///////////////////////////////verify deleted response
        APIResponse retrieveEvent1= apiReq.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam("page","1").setQueryParam("limit","12")
                        .setHeader("Authorization","Berar "+token));
        Assert.assertTrue(retrieveEvent1.ok());
        List<Integer> allEveId2 = JsonPath.read(retrieveEvent1.text(),"$.data[*].id");
        Assert.assertFalse(allEveId2.contains(retrieveEvent1));


    }
}
