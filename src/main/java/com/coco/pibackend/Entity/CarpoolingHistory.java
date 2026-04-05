package com.coco.pibackend.Entity;

import com.coco.pibackend.Enum.TypeCovoiturage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CarpoolingHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_cov_history;
    private String destination;
    private Date heureDepart;
    private String lieuDepart;
    private int nbrPlaceDisponibles;
    private float montantContribution;
    private String voiture;
    private String point_intermediare;
    @Enumerated(EnumType.STRING)
    private TypeCovoiturage typeCovoiturage;
    private Boolean bagage;
    private int rating;

    @OneToOne
    private Carpoolingg carpooling;

    // announcer
    @ManyToOne
    private User userH;

    // researchers
    @ManyToMany
    private List<User> chercheursH;

    // accepted researchers
    @ManyToMany
    private List<User> utilisateursConfirmesH;
}
