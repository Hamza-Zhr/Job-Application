package com.zhr.backend.Service;

import com.zhr.backend.model.Application;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicationService {

    // Récupère le dossier parent du backend
    private final String BASE_DIR = System.getProperty("user.dir");
    private final String UPLOAD_DIR = Paths.get(BASE_DIR).getParent().resolve("applicants").toString();


    private final String DATA_DIR = "data/";

    public Application saveApplication(
            String firstName,
            String lastName,
            String email,
            String phone,
            MultipartFile resume
    ) throws IOException {
        // ====== Sauvegarde du CV ======

        // ====== Créer dossier applicants s'il n'existe pas ======
        Path uploadPath = Paths.get(UPLOAD_DIR);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // ====== Générer nom unique ======
        String fileName = System.currentTimeMillis() + "_" + resume.getOriginalFilename();

        Path filePath = uploadPath.resolve(fileName);

        // ====== Sauvegarder fichier ======
        Files.copy(resume.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // ====== Créer l'objet Application ======

        Application application = new Application();
        application.setFirstName(firstName);
        application.setLastName(lastName);
        application.setEmail(email);
        application.setPhone(phone);
        application.setResumeFileName(fileName);
        application.setSubmittedAt(LocalDateTime.now());

        // ====== Sauvegarde dans condidat.json ======

        File dataDirectory = new File(DATA_DIR);
        if (!dataDirectory.exists()) {
            dataDirectory.mkdir();
        }

        Path jsonPath = Paths.get(DATA_DIR + "condidat.json");
        ObjectMapper mapper = new ObjectMapper();
        mapper.isEnabled(SerializationFeature.INDENT_OUTPUT);

        List<Application> applications = new ArrayList<>();

        // Si le fichier existe, lire les données existantes
        if (Files.exists(jsonPath)) {
            applications = mapper.readValue(jsonPath.toFile(), new TypeReference<List<Application>>() {});
        }

        // Ajouter la nouvelle candidature
        applications.add(application);

        // Réécrire le fichier JSON
        mapper.writeValue(jsonPath.toFile(), applications);

        return application;
    }
}
