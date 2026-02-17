package com.assignment.pojo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import com.google.api.client.util.Key;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventData {
    @Key
    @Builder.Default
    private String type = "event";//as this is event request we are defaulting the type

    @Key
    private EventAttributes attributes;
}
