package com.salonTop.entity.DTO;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {
    private String name;
    private String email;
    private String phone;
    private String address;
    private String preferredStylist;
    private String notes;
}
