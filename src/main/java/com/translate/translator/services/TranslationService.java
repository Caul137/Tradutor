package com.translate.translator.services;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class TranslationService {

    private final RestClient restClient;

    public TranslationService() {
        this.restClient = RestClient.create();
    }

    public String translate(String text, String sourceLang, String targetLang) {
        String source = (sourceLang == null || sourceLang.isBlank() || "auto".equalsIgnoreCase(sourceLang))
                ? "en"
                : sourceLang;

        MyMemoryResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.mymemory.translated.net")
                        .path("/get")
                        .queryParam("q", text)
                        .queryParam("langpair", source + "|" + targetLang)
                        .build())
                .retrieve()
                .body(MyMemoryResponse.class);

        if (response == null || response.responseData() == null || response.responseData().translatedText() == null) {
            throw new IllegalStateException("Empty translation response");
        }

        return response.responseData().translatedText();
    }

    private record MyMemoryResponse(ResponseData responseData) {}
    private record ResponseData(String translatedText) {}

}
