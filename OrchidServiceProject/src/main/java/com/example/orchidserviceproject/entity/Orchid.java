package com.example.orchidserviceproject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "orchids")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Orchid implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orchid_id")
    private Long orchidId;

    @Column(name = "orchid_name")
    private String orchidName;

    @Column(name = "is_natural", columnDefinition = "bit default 0")
    private boolean isNatural;

    @Column(name = "orchid_description")
    private String orchidDescription;

    @Column(name = "price")
    private Double price;

    @Column(name = "orchid_url")
    private String orchidUrl;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
