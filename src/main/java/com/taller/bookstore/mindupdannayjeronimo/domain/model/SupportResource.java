package com.taller.bookstore.mindupdannayjeronimo.domain.model;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.ResourceCategory;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "support_resources")
public class SupportResource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ResourceCategory category;

    @Column(nullable = false, length = 700)
    private String description;

    @Column(nullable = false, length = 255)
    private String url;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RiskLevel minRiskLevel;

    @Column(nullable = false)
    private boolean active = true;
}
