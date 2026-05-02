package com.urlshortner.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="url_mapping")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class UrlMapping {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true)
    private String originalUrl;
    @Column(nullable=false, unique=true)
    private String shortCode;
    @Column(nullable=false)
    private LocalDateTime createdAt;



}
