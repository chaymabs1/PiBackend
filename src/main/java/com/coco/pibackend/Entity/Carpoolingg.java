package com.coco.pibackend.Entity;

import com.coco.pibackend.Enum.TypeCovoiturage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Carpoolingg implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_anno_cov;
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

    @Column(length = 2147483647)
    private String photo;
    // announcer
    @ManyToOne
    private User user;

    // researchers
    @ManyToMany
    private List<User> chercheurs;

    // accepted researchers
    @ManyToMany
    private List<User> utilisateursConfirmes;

    //carpooling history
    @OneToOne(mappedBy = "carpooling", cascade = CascadeType.ALL)
    private CarpoolingHistory carpoolingHistory;

    @ManyToMany(fetch = FetchType.EAGER ,cascade =  CascadeType.ALL)
    @JoinTable(name = "carpooling_image" ,joinColumns = {@JoinColumn(name = "carpooling_idd")}
            ,inverseJoinColumns = {@JoinColumn (name = "image_idd")})
    private Set<ImageModel> imageModels;
    private Boolean status;

}
