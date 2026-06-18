package com.example.servicecategory.models.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories",schema = "public")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",length = 100)
    private String name;

}
