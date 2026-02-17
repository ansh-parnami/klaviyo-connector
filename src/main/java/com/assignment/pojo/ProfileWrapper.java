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
public class ProfileWrapper {
    @Key
    private ProfileData data;

    public ProfileWrapper(ProfileAttributes attributes) {
        this.data = new ProfileData("profile", attributes);
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class ProfileData {
        @Key
        private String type;
        @Key
        private ProfileAttributes attributes;
    }
}