package com.zhr.backend.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class RecaptchaService {

    private String recaptchaSecret="6Lejg3EsAAAAACp8u6X4BGaUwTbonLMzdwrUqL3I";

    private static final String RECAPTCHA_VERIFY_URL =
            "https://www.google.com/recaptcha/api/siteverify";

    public boolean verify(String token) {
        RestTemplate restTemplate = new RestTemplate();
        Map<String, String> body = Map.of(
                "secret", recaptchaSecret,
                "response", token
        );

        Map response = restTemplate.postForObject(RECAPTCHA_VERIFY_URL + "?secret={secret}&response={response}",
                null, Map.class, body);

        return response != null && Boolean.TRUE.equals(response.get("success"));
    }
}
