package com.coco.pibackend.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
public class SearchRequest {
    private String destination;
    private Date heureDepart;
    private String lieuDepart;

}
