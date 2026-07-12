package com.slimycode.controller;

import com.slimycode.vo.UrlRequest;
import com.slimycode.vo.UrlResponse;
import com.slimycode.services.ExpanderService;
import com.slimycode.services.ShortnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.slimycode.constants.SpringConstants.BASE_URL;

@RestController
public class UrlController {

    @Autowired
    private ShortnerService shortnerService;

    @Autowired
    private ExpanderService expanderService;

    @PostMapping("/v1/url")
    public ResponseEntity<UrlResponse> saveUrl(@RequestBody UrlRequest request) throws Exception {
        try {
            UrlResponse response = new UrlResponse();
            response.setLongUrl(request.getLongUrl());
            response.setShortUrl(BASE_URL + shortnerService.shortSaver(request.getLongUrl()));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new Exception("Error saving URL: " + e.getMessage());
        }
    }

    @GetMapping("/v1/url/{id}")
    public ResponseEntity<UrlResponse> getUrl(@PathVariable String id) throws Exception {
        try {
            UrlResponse response = new UrlResponse();
            response.setLongUrl(expanderService.expandUrl(id));
            response.setShortUrl(BASE_URL + id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new Exception("Error retrieving URL: " + e.getMessage());
        }
    }
}