package com.example.parcialtemplate.Controller;

import com.example.parcialtemplate.DTO.Request.MagicProviderRequest;
import com.example.parcialtemplate.DTO.Response.MagicProviderResponse;
import com.example.parcialtemplate.Service.MagicProviderService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/providers")
@AllArgsConstructor
public class MagicProviderController {
    private final MagicProviderService magicProviderService;

    @PostMapping("/")
    ResponseEntity<MagicProviderResponse> createProvider(@Valid @RequestBody MagicProviderRequest provider) {
        return ResponseEntity.status(HttpStatus.CREATED).body(magicProviderService.createProvider(provider));
    }

    @GetMapping("/{id}")
    ResponseEntity<MagicProviderResponse> getProviderById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(magicProviderService.getProviderById(id));
    }

    @PutMapping("/{id}")
    ResponseEntity<MagicProviderResponse> updateProvider(@PathVariable UUID id, @Valid @RequestBody MagicProviderRequest provider) {
        return ResponseEntity.status(HttpStatus.OK).body(magicProviderService.updateProvider(id, provider));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteProvider(@PathVariable UUID id) {
        magicProviderService.deleteProvider(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
