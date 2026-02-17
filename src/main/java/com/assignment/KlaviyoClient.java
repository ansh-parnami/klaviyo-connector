package com.assignment;

import com.assignment.pojo.EventRequest;
import com.assignment.pojo.EventsResponse;
import com.google.api.client.http.*;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.http.json.JsonHttpContent;
import com.google.api.client.json.gson.GsonFactory;

import java.io.IOException;

public class KlaviyoClient {

    private final HttpRequestFactory requestFactory;
    private final String BASE_URL="https://a.klaviyo.com/api/events";


    public KlaviyoClient(KlaviyoConfig configProvider) {

        KlaviyoAuthenticator authenticator = new KlaviyoAuthenticator(configProvider);
        HttpTransport transport = new NetHttpTransport();


        this.requestFactory = transport.createRequestFactory(request -> {
             authenticator.initialize(request);

            request.setParser(new GsonFactory().createJsonObjectParser());
            request.getHeaders().set("revision", "2026-01-15");

        });
    }
    void createEvent(EventRequest requestBody){
        System.out.println("sending event to klaviyo");
        GenericUrl requestUrl=new GenericUrl(BASE_URL);

        JsonHttpContent content = new JsonHttpContent(new GsonFactory(), requestBody);

        try {
            HttpRequest request = requestFactory.buildPostRequest(requestUrl, content);
            HttpResponse response = request.execute();

            System.out.println("Event Created: " + response.getStatusCode());
            response.disconnect();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    EventsResponse getEvents(){
        GenericUrl requestUrl=new GenericUrl(BASE_URL);
        EventsResponse responseBody;
        try {
            HttpRequest request = requestFactory.buildGetRequest(requestUrl);
            HttpResponse response = request.execute();
             responseBody=response.parseAs(EventsResponse.class);

            System.out.println(responseBody);

            if (responseBody.data != null) {
                for (EventsResponse.EventData event : responseBody.data) {
                    System.out.println(event);
                }
            } else {
                System.out.println("No data found.");
            }
            System.out.println("Events Fetched: " + response.getStatusCode());
            response.disconnect();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return responseBody;
    }

}
