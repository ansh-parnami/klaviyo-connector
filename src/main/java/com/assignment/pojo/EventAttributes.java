package com.assignment.pojo;

import com.google.api.client.util.Key;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventAttributes {
    @Key
    private Map<String, Object> properties;

    @Key
    private MetricWrapper metric;

    @Key
    private ProfileWrapper profile;

    @Key
    private Double value;

    @Key("value_currency")
    private String valueCurrency;

    @Key("unique_id")
    private String uniqueId;

    @Key
    private String time;}