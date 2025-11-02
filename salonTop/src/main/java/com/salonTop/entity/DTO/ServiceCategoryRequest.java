package com.salonTop.entity.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceCategoryRequest {
    private String name;
    private String description;
}
