package com.portfolio.manual.domain.manual.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "manual")
@Getter
@NoArgsConstructor
public class Manual {

    @Id
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private String menuCode;

    private LocalDateTime createdAt;
}
