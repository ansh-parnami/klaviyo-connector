package com.assignment.pojo;


import com.google.api.client.util.Key;
import lombok.Data;

import java.util.List;
import java.util.Map;


@Data
public class EventsResponse {

    @Key
    public List<EventData> data;

    @Key
    public PaginationLinks links;

    @Key
    public List<IncludedMetric> included;

    // --- 1. Main Data Object (The Event) ---
    @Data
    public static class EventData {
        @Key
        public String type;

        @Key
        public String id;

        @Key
        public EventAttributes attributes;

        @Key
        public SelfLink links;

        @Key
        public Relationships relationships;
    }


    @Data
    public static class EventAttributes {
        @Key
        public Long timestamp;

        @Key("event_properties")
        public Map<String, Object> eventProperties; // Map for dynamic objects as mentioned in the create event pojos also

        @Key
        public String datetime;

        @Key
        public String uuid;
    }


    @Data
    public static class Relationships {
        @Key
        public SingleRelationship profile;

        @Key
        public SingleRelationship metric;

        @Key
        public MultiRelationship attributions;
    }

    @Data
    public static class SingleRelationship {
        @Key
        public RelationshipData data;

        @Key
        public RelationshipLinks links;
    }
    @Data
    public static class MultiRelationship {
        @Key
        public List<RelationshipData> data;

        @Key
        public RelationshipLinks links;
    }
    @Data
    public static class RelationshipData {
        @Key
        public String type;

        @Key
        public String id;
    }

    @Data
    public static class RelationshipLinks {
        @Key
        public String self;

        @Key
        public String related;
    }


    @Data
    public static class IncludedMetric {
        @Key
        public String type;

        @Key
        public String id;

        @Key
        public MetricAttributes attributes;

        @Key
        public SelfLink links;
    }
    @Data
    public static class MetricAttributes {
        @Key
        public String name;

        @Key
        public String created;

        @Key
        public String updated;

        @Key
        public Map<String, Object> integration;
    }


    @Data
    public static class PaginationLinks {
        @Key
        public String self;
        @Key
        public String first;
        @Key
        public String last;
        @Key
        public String prev;
        @Key
        public String next;
    }
    @Data
    public static class SelfLink {
        @Key
        public String self;
    }
}