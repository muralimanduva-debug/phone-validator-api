package com.example;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api")
@Tag(name = "Phone Validator", description = "Validates phone numbers across the globe")
public class PhoneController {

    private static final String DEFAULT_REGION = "IN";

    @Operation(summary = "Validate via POST", description = "Send phone number as JSON body. Best for numbers with special characters.")
    @PostMapping("/validate")
    public ResponseEntity<PhoneResult> validate(@RequestBody PhoneRequest request) {
        String region = resolveRegion(request.getDefaultRegion());
        String phone  = sanitize(request.getPhoneNumber());
        System.out.println("POST | phone: [" + phone + "] region: [" + region + "]");
        PhoneResult result = PhoneNumberValidator.validate(phone, region);
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Validate via GET", description = "Pass phone number as query parameter. Use %2B instead of + in the URL.")
    @GetMapping("/validate")
    public ResponseEntity<PhoneResult> validateGet(
            HttpServletRequest httpRequest,
            @Parameter(description = "Region code e.g. IN, US, GB. Optional if number has country code.")
            @RequestParam(required = false) String region) {

        String rawQuery = httpRequest.getQueryString();
        String rawPhone = extractRawPhone(rawQuery);
        String safePlus = rawPhone.replace("+", "%2B");
        String phone    = URLDecoder.decode(safePlus, StandardCharsets.UTF_8);
        String cleaned  = sanitize(phone);
        String resolved = resolveRegion(region);

        System.out.println("GET | raw:     [" + rawPhone + "]");
        System.out.println("GET | decoded: [" + phone + "]");
        System.out.println("GET | cleaned: [" + cleaned + "] region: [" + resolved + "]");

        PhoneResult result = PhoneNumberValidator.validate(cleaned, resolved);
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Validate a list of numbers", description = "Send multiple phone numbers in one request.")
    @PostMapping("/validate/bulk")
    public ResponseEntity<java.util.List<PhoneResult>> validateBulk(
            @RequestBody java.util.List<PhoneRequest> requests) {
        java.util.List<PhoneResult> results = new java.util.ArrayList<>();
        for (PhoneRequest request : requests) {
            String region = resolveRegion(request.getDefaultRegion());
            String phone  = sanitize(request.getPhoneNumber());
            results.add(PhoneNumberValidator.validate(phone, region));
        }
        return ResponseEntity.ok(results);
    }

    private String extractRawPhone(String rawQuery) {
        if (rawQuery == null) return "";
        for (String param : rawQuery.split("&")) {
            if (param.startsWith("phone=")) {
                return param.substring("phone=".length());
            }
        }
        return "";
    }

    private String sanitize(String phone) {
        if (phone == null) return null;
        String cleaned = phone.trim();
        if (cleaned.startsWith(" "))  { cleaned = "+" + cleaned.trim(); }
        if (cleaned.startsWith("+"))  { return cleaned; }
        if (cleaned.startsWith("00")) { return "+" + cleaned.substring(2); }
        if (cleaned.startsWith("0"))  { return cleaned.substring(1); }
        return cleaned;
    }

    private String resolveRegion(String region) {
        return (region != null && !region.isBlank()) ? region.toUpperCase() : DEFAULT_REGION;
    }
}