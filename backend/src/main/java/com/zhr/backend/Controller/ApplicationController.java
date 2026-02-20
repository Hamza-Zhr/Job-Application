package com.zhr.backend.Controller;

import com.zhr.backend.Dto.ApplicationDto;
import com.zhr.backend.Service.ApplicationService;
import com.zhr.backend.Service.RecaptchaService;
import com.zhr.backend.model.Application;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ApplicationController {
    private ApplicationService applicationService;
    private RecaptchaService recaptchaService;

    // Taille max 5MB
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    // Extensions autorisées
    private static final List<String> ALLOWED_EXTENSIONS =
            Arrays.asList("pdf", "doc", "docx");

    // Content-Type autorisés
    private static final List<String> ALLOWED_CONTENT_TYPES =
            Arrays.asList(
                    "application/pdf",
                    "application/msword",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
            );

    public ApplicationController(ApplicationService applicationService, RecaptchaService recaptchaService) {
        this.applicationService = applicationService;
        this.recaptchaService = recaptchaService;

    }

    @PostMapping("/applications")
    public ResponseEntity<?> submitApplication(
            @Valid @ModelAttribute ApplicationDto dto,
            @RequestParam MultipartFile resume
    ) {

        // Vérifier le fichier
        if (resume == null || resume.isEmpty()) {
            return ResponseEntity.badRequest().body("Resume file is required");
        }

        //Vérifier taille fichier
        if (resume.getSize() > MAX_FILE_SIZE) {
            return ResponseEntity.badRequest().body("File size exceeds 5MB limit");
        }

        //Vérifier taille fichier
        String originalFilename = resume.getOriginalFilename();
        if (originalFilename == null || !originalFilename.contains(".")) {
            return ResponseEntity.badRequest().body("Invalid file name");
        }
        String extension = originalFilename
                .substring(originalFilename.lastIndexOf(".") + 1)
                .toLowerCase();

        //Vérifier Content-Type
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            return ResponseEntity.badRequest()
                    .body("Only PDF, DOC, and DOCX files are allowed");
        }


        // Vérifier reCAPTCHA
        if (dto.getRecaptcha() == null || dto.getRecaptcha().isEmpty() || !recaptchaService.verify(dto.getRecaptcha())) {
            return ResponseEntity.badRequest().body("Invalid reCAPTCHA");
        }

        try {

            Application application = applicationService.saveApplication(
                    dto.getFirstName(),
                    dto.getLastName(),
                    dto.getEmail(),
                    dto.getPhone(),
                    resume
            );

            return ResponseEntity.ok(application);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error submitting application");
        }
    }
}
