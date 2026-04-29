package com.micro.securityframework.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "scan_target")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScanTarget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String url;

    private String status;
}