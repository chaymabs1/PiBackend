package com.coco.pibackend.Controller;

import com.coco.pibackend.Service.ICarpoolinggServices;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1")
@Slf4j
public class SMSRestController {
    private final ICarpoolinggServices iCarpoolingServices;

    @PostMapping("/processSMS/{id_user}")
    public String processSMS(@PathVariable("id_user") int userId){

        log.info("processSms Started for userId : " + userId);
        return iCarpoolingServices.sendSMS(userId);
    }
}
