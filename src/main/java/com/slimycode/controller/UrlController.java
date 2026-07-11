package com.slimycode.controller;

import com.slimycode.VOs.UrlRequest;
import com.slimycode.VOs.UrlResponse;
import com.slimycode.services.ExpanderService;
import com.slimycode.services.ShortnerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.slimycode.constants.SpringConstants.BASE_URL;

@RestController
public class UrlController {
//    post mapping -> to save the long url(in response body as json aayega) and hash in db and return the short url
//    get mapping -> to get the long url form the hash and redirect to the long url

    @PostMapping("/v1/url")
    public ResponseEntity<UrlResponse> saveUrl(@RequestBody UrlRequest request) throws Exception {
        try {
            UrlResponse response = new UrlResponse();
            ShortnerService shortnerService = new ShortnerService();

            response.setLongUrl(request.getLongUrl());
            response.setShortUrl(BASE_URL + shortnerService.generateHash(request.getLongUrl()));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new Exception("Error saving URL: " + e.getMessage());
        }
    }

    @GetMapping("/v1/url/{id}")
    public ResponseEntity<UrlResponse> getUrl(@PathVariable String id) throws Exception {
        try {
            UrlResponse response = new UrlResponse();
            ExpanderService expanderService = new ExpanderService();

        } catch (Exception e) {
            throw new Exception("Error retrieving URL: " + e.getMessage());
        }
    }
}
