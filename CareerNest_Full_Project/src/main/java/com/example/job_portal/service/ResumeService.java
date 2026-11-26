package com.example.job_portal.service;

import com.example.job_portal.entity.JobApplication;
import com.example.job_portal.entity.User;
import com.example.job_portal.repository.JobApplicationRepository;
import com.example.job_portal.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.UUID;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ResumeService {
    private static final long MAX_RESUME_SIZE = 5L * 1024 * 1024;

    private final Path resumeDirectory = Paths.get("uploads", "resumes").toAbsolutePath().normalize();
    private final UserRepository users;
    private final JobApplicationRepository applications;

    public ResumeService(UserRepository users, JobApplicationRepository applications) {
        this.users = users;
        this.applications = applications;
    }
    @PostConstruct
    void createResumeDirectory() {
        try {
            Files.createDirectories(resumeDirectory);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not create resume storage directory", exception);
        }
    }

    @Transactional
    public User upload(User user, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Choose a resume file");
        }
        if (file.getSize()> MAX_RESUME_SIZE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resume must be 5 MB or smaller");
        }
        String originalName = StringUtils.cleanPath(file.getOriginalFilename() == null ? "resume" : file.getOriginalFilename());
        String extension = extensionOf(originalName);
        if (!extension.equals("pdf") && !extension.equals("doc") && !extension.equals("docx")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Only PDF, DOC or DOCX files are allowed");
        }
        String storedName = user.getId() + "-" + UUID.randomUUID() + "." + extension;
        Path destination = safeResolve(storedName);
        try {
            file.transferTo(destination);
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Could not save resume");
        }
        user.setResumeStoredName(storedName);
        user.setResumeOriginalName(originalName);
        user.setResumeContentType(contentTypeFor(extension));
        return users.save(user);
    }

    public ResponseEntity<Resource> downloadOwn(User user) {
        return download(user);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<Resource> downloadForRecruiter(Long applicationId, Long recruiterId) {
        JobApplication application = applications.findByIdAndJob_Recruiter_Id(applicationId,
            recruiterId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Application not found"));
        return download(application.getApplicant());
    }

    private ResponseEntity<Resource> download(User user) {
        if (user.getResumeStoredName() == null || user.getResumeStoredName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No resume uploaded");
        }
        Path file = safeResolve(user.getResumeStoredName());
        if (!Files.isRegularFile(file)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume file not found");
        }
        String originalName = user.getResumeOriginalName() == null ? "resume" : user.getResumeOriginalName();
        MediaType mediaType = "application/pdf".equals(user.getResumeContentType()) ? MediaType.APPLICATION_PDF : MediaType.APPLICATION_OCTET_STREAM;
        return ResponseEntity.ok().contentType(mediaType).header(HttpHeaders.CONTENT_DISPOSITION,
            ContentDisposition.attachment().filename(originalName).build().toString()).body(new FileSystemResource(file));
    }

    private Path safeResolve(String storedName) {
        Path file = resumeDirectory.resolve(storedName).normalize();
        if (!file.startsWith(resumeDirectory)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid resume path");
        }
        return file;
    }

    private String extensionOf(String fileName) {
        int dot = fileName.lastIndexOf('.');
        return dot<0 ? "" : fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
    }

    private String contentTypeFor(String extension) {
        return extension.equals("pdf") ? "application/pdf" : "application/octet-stream";
    }
}
