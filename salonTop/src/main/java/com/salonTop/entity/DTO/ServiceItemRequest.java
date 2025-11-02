package com.salonTop.entity.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceItemRequest {
    private String name;
    private String description;
    private Integer durationInMinutes;
    private Double price;
    private Long categoryId;
}
