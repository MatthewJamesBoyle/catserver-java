package com.catserver.controller;

import com.catserver.domain.CatResult;
import com.catserver.service.CatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatController {

    private static final Logger log = LoggerFactory.getLogger(CatController.class);

    private final CatService catService;

    public CatController(CatService catService) {
        this.catService = catService;
    }

    @GetMapping("/")
    public ResponseEntity<CatResult> getCatImageAndFact() {
        try {
            CatResult result = catService.getImageAndFact();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.error("Error getting cat image and fact", e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
