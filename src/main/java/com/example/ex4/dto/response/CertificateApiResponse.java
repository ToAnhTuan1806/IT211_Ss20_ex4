package com.example.ex4.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateApiResponse {

    private String id;

    private String studentName;

    private String courseTitle;

    private String certificateUrl;
}