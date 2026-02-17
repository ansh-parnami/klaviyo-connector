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
public class ProfileAttributes {
    @Key
    private String email;

    @Key("phone_number")
    private String phoneNumber;

    @Key("external_id")
    private String externalId;

    @Key("first_name")
    private String firstName;

    @Key("last_name")
    private String lastName;

    @Key
    private String organization;

    @Key
    private String title;

    @Key
    private String image;

    @Key
    private ProfileLocation location;

    @Key
    private Map<String, Object> properties;
    // using a map here as these are dynamic not something that
    // can be moulded in a class
}