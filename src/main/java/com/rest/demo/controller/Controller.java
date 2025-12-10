package com.rest.demo.controller;

import com.rest.demo.service.RestServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {

    @Autowired
    private RestServices restServices;

    @GetMapping("/Heading")
    public ResponseEntity<?> getTopHeading(@RequestParam(value = "country") String country){
        return ResponseEntity.ok(restServices.getTopHeadings(country));
    }

}
