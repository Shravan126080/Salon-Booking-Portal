package com.salonTop.entity.DTO;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequest {
    private Long customerId;
    private Long serviceId;
    private Long stylistId; // optional
    private LocalDateTime startTime;

}

