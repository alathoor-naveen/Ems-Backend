package com.amaglesoftware.ems.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.amaglesoftware.ems.entity.Document;
import com.amaglesoftware.ems.service.DocumentService;

@RestController
@RequestMapping("/api/employees/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    public ResponseEntity<Document> createDocument(@RequestBody Document document) {
        return ResponseEntity.ok(documentService.saveDocument(document));
    }

  
}
