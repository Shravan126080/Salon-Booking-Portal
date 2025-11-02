package com.salonTop.entity.DTO;



import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitHistoryRequest {
    private Long customerId;
    private LocalDateTime visitTime;
    private String notes;
    private String serviceName;
    private Double amountPaid;
}
