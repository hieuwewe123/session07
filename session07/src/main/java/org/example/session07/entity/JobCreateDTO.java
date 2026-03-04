package org.example.session07.entity;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobCreateDTO {

    @NotBlank(message = "Tiêu đề tin tuyển dụng không được để trống")
    private String title;

    @NotNull(message = "Thông tin công ty là bắt buộc")
    @Valid
    private CompanyDTO company;

    @Min(value = 0, message = "Lương tối thiểu không được âm")
    private Integer salaryMin;

    @Min(value = 0, message = "Lương tối đa không được âm")
    private Integer salaryMax;
}
