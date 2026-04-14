package com.mateo.nueve.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "campo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Campo {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     @Column(nullable = false)
     private String nombre;

     @Column(nullable = false)
     private Double hectareasTotales;

     @ManyToOne
     @JoinColumn(name = "productor_id", nullable = false)
     private Productor productor;

     @OneToMany(mappedBy = "campo")
     private List<Lote> lotes = new ArrayList<>();
}