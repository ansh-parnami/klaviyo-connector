package com.assignment;

import com.assignment.pojo.EventsResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.testing.http.MockHttpTransport;
import com.google.api.client.testing.http.MockLowLevelHttpResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test; // JUnit 5
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*; // JUnit 5 static imports

public class AppTest {

    @Test
    public void testGetEventsDataTypes() throws IOException {

        KlaviyoClient client = new KlaviyoClient(() -> "pk_459bed0b44a5bd4c41012556c1f8906c66",new NetHttpTransport());

        EventsResponse response = client.getEvents();
        assertNotNull(response.data, "Response data should not be null");

        EventsResponse.EventData event = response.data.get(0);
        assertInstanceOf(String.class, event.type);
        assertInstanceOf(String.class, event.id);
        assertInstanceOf(Long.class, event.attributes.timestamp);
        assertInstanceOf(java.util.Map.class, event.attributes.eventProperties);
        Object price = event.attributes.eventProperties.get("Price");
        Object item = event.attributes.eventProperties.get("Item Name");

        if (price != null) {
            assertInstanceOf(Double.class, price);
        }
        assertInstanceOf(String.class, item);
        assertInstanceOf(java.util.List.class, response.data);
    }

    @Test
    public void testAppWithEmptyKlaviyoResponse() {
        EventsResponse emptyResponse = new EventsResponse();
        emptyResponse.data = new ArrayList<>();

        KlaviyoClient mockClient = Mockito.mock(KlaviyoClient.class);
        Mockito.when(mockClient.getEvents()).thenReturn(emptyResponse);

        EventsResponse result = mockClient.getEvents();

        assertNotNull(result.data);
        assertTrue(result.data.isEmpty());
    }

    @Test
    public void testApiKeyInCaseOfWrongKey() {
        KlaviyoClient client = new KlaviyoClient(() -> "wrong",new NetHttpTransport());

        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            client.getEvents();
        });

        Throwable rootCause = thrown.getCause();
        assertInstanceOf(HttpResponseException.class, rootCause);

        HttpResponseException httpError = (HttpResponseException) rootCause;
        int statusCode = httpError.getStatusCode();

        assertTrue(statusCode == 401 || statusCode == 403,
                "Status code should be 401 or 403, but got: " + statusCode);
    }

    @Test
    @DisplayName("Null Handling: Should not crash if 'data' field is missing in JSON")
    void testMissingDataField() {

        String jsonMissingData = "{ \"links\": { \"self\": \"url\" } }";

        MockHttpTransport mockTransport = new MockHttpTransport.Builder()
                .setLowLevelHttpResponse(new MockLowLevelHttpResponse()
                        .setStatusCode(200)
                        .setContent(jsonMissingData))
                .build();


        KlaviyoClient client = new KlaviyoClient(() -> "pk_459bed0b44a5bd4c41012556c1f8906c66", mockTransport);


        // If code wasn't null-safe, this would have thrown a NullPointerException
        assertDoesNotThrow(() -> {
            EventsResponse response = client.getEvents();
            assertNull(response.data, "Data should be null because it was missing in JSON");
        });
    }

}