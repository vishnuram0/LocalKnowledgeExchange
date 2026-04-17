package com.example.localKnowledgeExchange.entity;

import com.example.localKnowledgeExchange.model.Roles;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    @Column(unique = true,nullable = false)
    private String email;
    private String password;
    private String domain; //eg:java ,sales,python
    private String city;
    private int experience;  //in years
   @Enumerated(EnumType.STRING)
    private Roles role;
    @JsonIgnore
    @ManyToMany(mappedBy = "members")
    private Set<Community> communities = new HashSet<>();

}
