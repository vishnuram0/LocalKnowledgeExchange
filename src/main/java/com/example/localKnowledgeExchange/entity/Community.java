package com.example.localKnowledgeExchange.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity @Getter @Setter @NoArgsConstructor
@AllArgsConstructor  @Builder
public class Community {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String name;  //e.g. java developers,a.i community
    private String domain; //e.g. "java","sales","python"
    private String city;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private Users createdBy; //creator of the community
    @ManyToMany
    @JoinTable(
            name = "community_members",
            joinColumns = @JoinColumn(name = "community_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<Users> members =new HashSet<>();
    @ManyToMany
    @JoinTable(
            name = "community_admins",
            joinColumns = @JoinColumn(name = "community_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<Users> admins = new HashSet<>();

}
