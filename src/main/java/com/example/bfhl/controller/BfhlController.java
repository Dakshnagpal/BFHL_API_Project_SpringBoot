
package com.example.bfhl.controller;

import com.example.bfhl.model.BfhlResponse;
import com.example.bfhl.service.BfhlService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class BfhlController {

    private final BfhlService service;
    private final String EMAIL = "daksh3806.beai23@chitkara.edu.in";

    public BfhlController(BfhlService service) {
        this.service = service;
    }

    @PostMapping("/bfhl")
    public BfhlResponse bfhl(@RequestBody Map<String, Object> request) {

        if (request.size() != 1) {
            return new BfhlResponse(false, EMAIL, "Invalid request format");
        }

        if (request.containsKey("fibonacci")) {
            int n = (int) request.get("fibonacci");
            return new BfhlResponse(true, EMAIL, service.fibonacci(n));
        }

        if (request.containsKey("prime")) {
            List<Integer> arr = (List<Integer>) request.get("prime");
            return new BfhlResponse(true, EMAIL, service.filterPrimes(arr));
        }

        if (request.containsKey("lcm")) {
            List<Integer> arr = (List<Integer>) request.get("lcm");
            return new BfhlResponse(true, EMAIL, service.lcm(arr));
        }

        if (request.containsKey("hcf")) {
            List<Integer> arr = (List<Integer>) request.get("hcf");
            return new BfhlResponse(true, EMAIL, service.hcf(arr));
        }

        if (request.containsKey("AI")) {
            String question = (String) request.get("AI");
            return new BfhlResponse(true, EMAIL, service.getAIAnswer(question));
        }

        return new BfhlResponse(false, EMAIL, "Invalid key");
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> res = new HashMap<>();
        res.put("is_success", true);
        res.put("official_email", EMAIL);
        return res;
    }
}
