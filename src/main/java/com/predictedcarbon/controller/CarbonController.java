package com.predictedcarbon.controller;

import com.predictedcarbon.dto.SuggestedValues;
import com.predictedcarbon.service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarbonController {

    @Autowired
    private PredictionService predictionService;

    @GetMapping("/predict")
    public double predictCarbon(@RequestParam double electricity, @RequestParam double petrol, @RequestParam double wastage){
       double predictedCarbon= predictionService.predictCarbon(electricity, petrol, wastage);
       System.out.println(predictedCarbon);
       return predictedCarbon;
    }


    @GetMapping("/predictcarbon")
    public SuggestedValues predictCarbons(@RequestParam double electricity, @RequestParam double petrol, @RequestParam double wastage){
        SuggestedValues predictedCarbon= predictionService.predict(electricity, petrol, wastage);
        System.out.println(predictedCarbon);
        return predictedCarbon;
    }






}
