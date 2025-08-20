package com.ianj751.image_processing.Controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ianj751.image_processing.Model.TransformationRequest;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/images")
public class ImageController {
    @PostMapping("{id}/transform")
    public String postMethodName(@RequestBody @Valid TransformationRequest transformations) {

        return transformations.toString();
    }

    @GetMapping("{id}")
    public String RetrieveImage(@PathVariable String id) {
        return id;
    }

}
