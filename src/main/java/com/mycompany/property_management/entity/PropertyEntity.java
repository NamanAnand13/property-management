package com.mycompany.property_management.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PROPERTY_TABLE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PropertyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "Property_Title", nullable = false)
    private String title;
    private String description;
    private String ownerName;
    @Column(name = "Email", nullable = false)
    private String ownerEmail;
    private Double price;
    private String address;
}
