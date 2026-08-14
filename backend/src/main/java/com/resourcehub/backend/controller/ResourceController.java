package com.resourcehub.backend.controller;

import com.resourcehub.backend.entity.Resource;
import com.resourcehub.backend.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    // 1. File Upload Endpoint
    @PostMapping("/upload")
    public ResponseEntity<?> uploadResource(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("category") String category,
            @RequestParam(value = "tags", required = false) String tags,
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") Long userId) {

        try {
            Resource savedResource = resourceService.saveResource(title, description, category, tags, file, userId);
            return ResponseEntity.ok(savedResource);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Upload failed: " + e.getMessage());
        }
    }

    // 2. Get All Resources Endpoint
    @GetMapping
    public ResponseEntity<List<Resource>> getAllResources() {
        return ResponseEntity.ok(resourceService.getAllResources());
    }

    // 3. Get Resources By User ID Endpoint
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Resource>> getResourcesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(resourceService.getResourcesByUserId(userId));
    }

    // 4. Delete Resource Endpoint
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResource(@PathVariable Long id) {
        try {
            resourceService.deleteResource(id);
            return ResponseEntity.ok("Resource deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to delete resource: " + e.getMessage());
        }
    }
}