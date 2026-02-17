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
public class EventRequest {
  @Key
  EventData data;
}
