package com.coco.pibackend.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Email {
    private String from;
    private String to;
    private String subject;
    private String text;
}
