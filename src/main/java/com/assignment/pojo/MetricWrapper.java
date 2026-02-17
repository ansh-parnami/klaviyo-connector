package com.assignment.pojo;

import com.google.api.client.util.Key;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetricWrapper {
    @Key
    private MetricData data;

    public MetricWrapper(String name) {
        this.data = new MetricData("metric", new MetricAttributes(name));
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class MetricData {
        @Key
        private String type;
        @Key
        private MetricAttributes attributes;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class MetricAttributes {
        @Key
        private String name;
    }
}