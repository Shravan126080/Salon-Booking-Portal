package com.salonTop.entity.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackRequest {
    private Long appointmentId;
    private Long customerId;

    private Integer rating; // 1-5
    private String comment;
}
