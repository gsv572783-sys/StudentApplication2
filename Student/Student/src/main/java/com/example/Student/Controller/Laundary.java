package com.example.Student.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/laundary", "/laundry"})
public class Laundary {

    @GetMapping
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Laundry service is running");
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getById(@PathVariable Long id) {
        return ResponseEntity.ok("Laundry request id: " + id);
    }
}

