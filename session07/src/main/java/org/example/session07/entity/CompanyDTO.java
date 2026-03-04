package org.example.session07.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyDTO {

    @NotBlank(message = "Tên công ty không được để trống")
    private String name;

    @NotBlank(message = "Mã số thuế không được để trống")
    @Size(min = 10, max = 13, message = "Mã số thuế phải từ 10 đến 13 ký tự")
    private String taxCode;
}