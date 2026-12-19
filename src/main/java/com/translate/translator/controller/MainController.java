package com.translate.translator.controller;


import com.translate.translator.services.TranslationService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/translate")
public class MainController {

    private final TranslationService translationService;

    public MainController(TranslationService translationService){
        this.translationService = translationService;
    }

    public record TranslateRequest(
            @NotBlank String text,
            String sourceLang,
            @NotBlank String targetLang
    )  {}

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public String translate(@RequestBody TranslateRequest request) {
        return translationService.translate(
                request.text,
                request.sourceLang(),
                request.targetLang()
        );
    }
}
