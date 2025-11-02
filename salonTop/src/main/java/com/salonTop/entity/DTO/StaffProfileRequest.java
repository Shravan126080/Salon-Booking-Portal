package com.salonTop.entity.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaffProfileRequest {
    private Long userId;
    private String specialization;
    private String shift;
    private Boolean available;
}
