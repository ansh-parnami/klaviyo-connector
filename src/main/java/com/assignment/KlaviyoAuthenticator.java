package com.assignment;

import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import java.io.IOException;

public class KlaviyoAuthenticator implements HttpExecuteInterceptor, HttpRequestInitializer {


    private final KlaviyoConfig configProvider;

    public KlaviyoAuthenticator(KlaviyoConfig configProvider) {
        this.configProvider = configProvider;
    }


    @Override
    public void initialize(HttpRequest request) {
        request.setInterceptor(this);
    }

    @Override
    public void intercept(HttpRequest request) throws IOException {

        String key = configProvider.getApiKey();

        if (key == null || key.trim().isEmpty()) {
            throw new IOException("null api key");
        }

        // Apply to Header
        request.getHeaders().setAuthorization("Klaviyo-API-Key " + key);
    }
}