package com.mateo.nueve.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;
@Entity
@Table(name = "agroquimico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agroquimico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String Composicion;

    @ManyToMany(mappedBy = "agroquimicos")
    private List<Siembra> siembras = new ArrayList<>();
}