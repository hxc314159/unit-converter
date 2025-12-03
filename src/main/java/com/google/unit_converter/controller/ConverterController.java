package com.google.unit_converter.controller;

//what is the function of two imported package below
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import com.google.unit_converter.service.UnitConverterService;


//@RestController
//public class ConverterController {
//
//    @GetMapping("/hello")
//    public String sayhello() {
//        return  "hello, you' re my first java Spring boot backend interface";
//    }
//}

@RestController
public class ConverterController {

    @Autowired
    private UnitConverterService unitConvertService;

    @GetMapping("/convertLength")
    public double convertUnitsL(
        @RequestParam String from,
        @RequestParam String to,
        @RequestParam double value
    ) {
        return unitConvertService.convertLength(value, from, to);
    }

    @GetMapping("/convertWeight")
    public double convertUnitsW(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double value
    ) {
        return  unitConvertService.convertWeight(value, from, to);
    }

    @GetMapping("/convertTemperate")
    public double convertUnitsT(
        @RequestParam String from,
        @RequestParam String to,
        @RequestParam double value
    ) {
        return unitConvertService.convertTemperate(value, from, to);
    }

}