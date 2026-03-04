package org.example.session07.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session07.entity.ApiResponse;
import org.example.session07.entity.Company;
import org.example.session07.entity.Job;
import org.example.session07.entity.JobCreateDTO;
import org.example.session07.repository.JobRepository;
import org.example.session07.validation.BusinessValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobRepository jobRepository;

    @PostMapping
    public ResponseEntity<ApiResponse<Job>> createJob(
            @Valid @RequestBody JobCreateDTO dto) {

        // ── Kiểm tra logic nghiệp vụ thủ công ───────────────────────────────
        if (dto.getSalaryMin() != null && dto.getSalaryMax() != null) {
            if (dto.getSalaryMin() > dto.getSalaryMax()) {
                throw new BusinessValidationException(
                        "Lương tối thiểu không được lớn hơn lương tối đa"
                );
            }
        }

        // Mapping DTO → Entity
        Company company = Company.builder()
                .name(dto.getCompany().getName())
                .taxCode(dto.getCompany().getTaxCode())
                .build();

        Job job = Job.builder()
                .title(dto.getTitle())
                .company(company)
                .salaryMin(dto.getSalaryMin())
                .salaryMax(dto.getSalaryMax())
                .build();

        Job saved = jobRepository.save(job);

        return new ResponseEntity<>(
                ApiResponse.success(saved, "Tạo tin tuyển dụng thành công"),
                HttpStatus.CREATED
        );
    }}