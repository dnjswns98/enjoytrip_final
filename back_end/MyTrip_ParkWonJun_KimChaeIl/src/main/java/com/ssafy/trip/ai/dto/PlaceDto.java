package com.ssafy.trip.ai.dto;

import lombok.Data;

@Data
public class PlaceDto {
    private String name;
    private String description;
    private String address;
    private String latitude;
    private String longitude;
}
