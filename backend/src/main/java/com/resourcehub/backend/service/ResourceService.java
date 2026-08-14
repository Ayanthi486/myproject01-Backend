package com.resourcehub.backend.service;

import com.resourcehub.backend.entity.Resource;
import com.resourcehub.backend.entity.User;
import com.resourcehub.backend.repository.ResourceRepository;
import com.resourcehub.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class ResourceService {

    @Autowired
    private ResourceRepository resourceRepository;

    @Autowired
    private UserRepository userRepository;

    private final String UPLOAD_DIR = "uploads/";

    public Resource saveResource(String title, String description, String category, String tags, MultipartFile file, Long userId) throws IOException {
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Resource resource = new Resource();
        resource.setTitle(title);
        resource.setDescription(description);
        resource.setCategory(category);
        resource.setTags(tags);
        resource.setFilePath(filePath.toString().replace("\\", "/"));
        resource.setFileType(file.getContentType());
        resource.setDownloadCount(0);
        resource.setUser(user);

        return resourceRepository.save(resource);
    }

    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }

    public List<Resource> getResourcesByUserId(Long userId) {
        return resourceRepository.findByUserId(userId);
    }

    public void deleteResource(Long id) {
        resourceRepository.deleteById(id);
    }
}