package com.assignment;

import com.assignment.pojo.*;
import com.google.api.client.http.javanet.NetHttpTransport;


import java.util.HashMap;
import java.util.Map;
import java.time.Instant;

/**
 * Project level summary -: Chose the events api of creating a event as a post call and and
 * fetching all the event as a get call as part of the assignment
 * utilized lombok for building the request easily and then printing the response also easily as it also provides
 * toString inside @Data annotation
 * main part was learning about http request factory,http response, execute, shutdown ,
 * generic url and build get request and build post request from the request
 * factory
 * @key annotation to properly build the json for requests
 * and receiving an parsing the json response using plain old java objects Pojo
 *
 *Then as discussed i used a functional interface for authentication which basically has the function get api key
 *stored the API key as env variable in run configuration
 * Then while initialziing the client we pass in a lambda of the func interface fetching the key
 * and during setting up the http initializer we set the interceptor which will set in the api key as header
 *
 *
 * TODO : junit test cases are left will complete them and update on chat
 */
public class App 
{
    public static void main( String[] args )
    {

        KlaviyoClient client = new KlaviyoClient(() -> System.getenv("KLAVIYO_API_KEY"),new NetHttpTransport());


        ProfileLocation location = ProfileLocation.builder()
                .address1("Faridabad")
                .city("Faridabad")
                .country("India")
                .zip("121002")
                .ip("192.168.1.1")
                .build();


        Map<String, Object> userProps = new HashMap<>();
        userProps.put("Plan", "Premium");

        ProfileAttributes profileAttributes = ProfileAttributes.builder()
                .email("ansh.parnami@cloudsufi.com")
                .phoneNumber("+91919191919")
                .firstName("Ansh")
                .lastName("Parnami")
                .location(location)
                .properties(userProps)
                .build();


        ProfileWrapper profileWrapper = new ProfileWrapper(profileAttributes);


        MetricWrapper metricWrapper = new MetricWrapper("Placed Order");

        Map<String, Object> eventProps = new HashMap<>();
        eventProps.put("Item Name", "RedTape Shoes");
        eventProps.put("Price", 120.0);

        EventAttributes eventAttributes = EventAttributes.builder()
                .metric(metricWrapper)
                .profile(profileWrapper)
                .properties(eventProps)
                .value(120.0)
                .valueCurrency("INR")
                .uniqueId("order_" + System.currentTimeMillis())
                .time(Instant.now().toString())
                .build();

        EventData eventData = EventData.builder()
                .type("event")
                .attributes(eventAttributes)
                .build();

        EventRequest requestPayload = EventRequest.builder()
                .data(eventData)
                .build();






       // client.createEvent(requestPayload);

     client.getEvents();

    }
}
