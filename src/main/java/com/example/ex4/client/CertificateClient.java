package com.example.ex4.client;

import com.example.ex4.dto.request.CertificateRequest;
import com.example.ex4.dto.response.CertificateApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "certificateClient",
        url = "${certificate.api.url}"
)
public interface CertificateClient {

    @PostMapping("/certificates")
    CertificateApiResponse create(@RequestBody CertificateRequest request);
}