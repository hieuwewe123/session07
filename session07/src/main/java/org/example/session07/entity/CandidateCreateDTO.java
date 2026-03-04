package org.example.session07.entity;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateCreateDTO {

    @NotBlank(message = "Họ và tên không được để trống")
    @Size(min = 5, max = 50, message = "Họ và tên phải từ 5 đến 50 ký tự")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Min(value = 18, message = "Tuổi phải từ 18 trở lên")
    private Integer age;

    @Min(value = 0, message = "Số năm kinh nghiệm không được âm")
    private Integer yearsOfExperience;

    // === Thêm mới ===
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(
            regexp = "^0(3[2-9]|5[6|8|9]|7[0|6-9]|8[0-6|8|9]|9[0-4|6-9])\\d{7}$",
            message = "Số điện thoại không hợp lệ (phải bắt đầu bằng 0, theo đầu số di động VN, đúng 10 số)"
    )
    private String phone;
}
