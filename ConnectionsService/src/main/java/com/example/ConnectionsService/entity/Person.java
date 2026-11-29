package com.example.ConnectionsService.entity;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.neo4j.core.schema.Node;

@Data
@Node
public class Person {
    @Id
    @GeneratedValue
    private Long id;

    private Long userId;

    private String name;
}
