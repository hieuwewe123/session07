package org.example.session07.controller;


import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session07.entity.ApiResponse;
import org.example.session07.entity.Candidate;
import org.example.session07.entity.CandidateCreateDTO;
import org.example.session07.entity.CandidateUpdateDTO;
import org.example.session07.repository.CandidateRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateRepository candidateRepository;

    @PostMapping
    public ResponseEntity<ApiResponse<Candidate>> createCandidate(
            @Valid @RequestBody CandidateCreateDTO dto) {

        Candidate candidate = Candidate.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .age(dto.getAge())
                .yearsOfExperience(dto.getYearsOfExperience())
                .build();

        Candidate saved = candidateRepository.save(candidate);

        ApiResponse<Candidate> response = ApiResponse.success(
                saved,
                "Tạo ứng viên thành công"
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Candidate>> updateCandidate(
            @PathVariable Long id,
            @Valid @ModelAttribute CandidateUpdateDTO updateDTO) {

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy ứng viên với ID: " + id));

        // Cập nhật chỉ các trường cần
        candidate.setAddress(updateDTO.getAddress());
        candidate.setBio(updateDTO.getBio());

        Candidate updated = candidateRepository.save(candidate);

        ApiResponse<Candidate> response = ApiResponse.success(
                updated,
                "Cập nhật hồ sơ thành công"
        );

        return ResponseEntity.ok(response);
    }
}
