package com.example.projects.app_forge.service;

import com.example.projects.app_forge.dto.project.FileContentResponse;
import com.example.projects.app_forge.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
