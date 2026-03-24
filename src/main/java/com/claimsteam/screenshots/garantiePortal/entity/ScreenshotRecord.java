package com.claimsteam.screenshots.garantiePortal.entity;

//import jakarta.persistence.*;
import java.time.LocalDateTime;

//@Entity
//@Table(name = "screenshot_records")
public class ScreenshotRecord {

 /*   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String srn;

    @Column(nullable = false)
    private String folderPath;

    @Column(nullable = false)
    private String screenshotName;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    // --- Constructors ---
    public ScreenshotRecord() {}

    public ScreenshotRecord(String srn, String folderPath, String screenshotName, LocalDateTime createdAt) {
        this.srn = srn;
        this.folderPath = folderPath;
        this.screenshotName = screenshotName;
        this.createdAt = createdAt;
    }*/

private Long id; // optional, you can generate manually
private String srn;
private String folderPath;
private String screenshotName;
private LocalDateTime createdAt;

// --- Constructors ---
public ScreenshotRecord(String srn, String folderPath, String screenshotName, LocalDateTime createdAt) {
    this.srn = srn;
    this.folderPath = folderPath;
    this.screenshotName = screenshotName;
    this.createdAt = createdAt;
}

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public String getSrn() {
        return srn;
    }

    public void setSrn(String srn) {
        this.srn = srn;
    }

    public String getFolderPath() {
        return folderPath;
    }

    public void setFolderPath(String folderPath) {
        this.folderPath = folderPath;
    }

    public String getScreenshotName() {
        return screenshotName;
    }

    public void setScreenshotName(String screenshotName) {
        this.screenshotName = screenshotName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

