package com.neel.opl.hospital_service.proxy;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HospitalReqProxy {
    private Long id;

    @NotBlank
    private String hospitalName;
    @Email(message = "Enter Valid email")
    @NotBlank(message = "Email can't be blank")
    private String email;
    private Long userId;
    @Size(min = 10,max = 10,message = "Phone number must be 10 digit")
    private String phone;
    @NotBlank(message = "You must need to enter liceneseNumber")
    private String licenseNumber;
    @NotBlank(message = "Please provide valid address")
    private String address;
}
