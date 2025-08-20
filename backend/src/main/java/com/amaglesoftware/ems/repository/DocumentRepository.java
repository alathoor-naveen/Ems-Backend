package com.amaglesoftware.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amaglesoftware.ems.entity.Document;

public interface DocumentRepository extends JpaRepository<Document, Integer> {
}
