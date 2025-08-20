package com.amaglesoftware.ems.service;


import org.springframework.stereotype.Service;

import com.amaglesoftware.ems.entity.Document;
import com.amaglesoftware.ems.repository.DocumentRepository;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentServiceImpl(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @Override
    public Document saveDocument(Document document) {
        return documentRepository.save(document);
    }

   
}
