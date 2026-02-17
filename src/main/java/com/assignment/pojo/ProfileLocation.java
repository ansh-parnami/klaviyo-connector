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
public class ProfileLocation {
    @Key
    private String address1;

    @Key
    private String address2;

    @Key
    private String city;

    @Key
    private String country;

    @Key
    private String region;

    @Key
    private String zip;

    @Key
    private String ip;
}