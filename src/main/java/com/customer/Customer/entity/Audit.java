package com.customer.Customer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="Audit")
public class Audit {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long Id;

    @Column(name="createdAt")
    private LocalDateTime createdAt;

    @Column(name="Developer_name")
    private String devName;

    @Column(name ="Time_taken")
    private String timeTaking;

    @Column(name ="Response_status")
    private String response;

    @Column(name ="http_method")
    private String http_method;

    @Column(name ="api_url")
    private String api_url;

}
