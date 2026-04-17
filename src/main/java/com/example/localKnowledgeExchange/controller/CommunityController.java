package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.dto.CommunityRequest;
import com.example.localKnowledgeExchange.entity.Community;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.service.CommunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("api/community")
@RequiredArgsConstructor
public class CommunityController {
    private final CommunityService communityService;

    @PostMapping("/create")
    public ResponseEntity<Community> createCommunity(@RequestBody CommunityRequest request
                                                           , Authentication authentication){
        String email= authentication.getName();//JWT gives logged-in email

        return ResponseEntity.ok(communityService.createCommunity(request,email));
    }
    @PostMapping("/{id}/join")
    public ResponseEntity<Community> joinCommunity(@PathVariable Long id,
                                                   Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(communityService.joinCommunity(id, email));
    }
    @GetMapping("/all")
    public ResponseEntity<List<Community>> getAllCommunities() {
        return ResponseEntity.ok(communityService.getAllCommunities());
    }

    @GetMapping("/{id}/members")
    public ResponseEntity<Set<Users>> getCommunityMembers(@PathVariable Long id) {
        return ResponseEntity.ok(communityService.getCommunityMembers(id));
    }
    @PostMapping("/{communityId}/removeUser/{userId}")
    public ResponseEntity<String> removeUser(
            @PathVariable Long communityId,
            @PathVariable Long userId,
            Principal principal) {

        String adminEmail = principal.getName();
        communityService.removeUserFromCommunity(communityId, userId, adminEmail);

        return ResponseEntity.ok("User removed successfully");
    }

    // Add co-admin (admin-only)
    @PostMapping("/{communityId}/addAdmin/{userId}")
    public ResponseEntity<String> addAdmin(
            @PathVariable Long communityId,
            @PathVariable Long userId,
            Principal principal) {

        String adminEmail = principal.getName();
        communityService.addAdminToCommunity(communityId, userId, adminEmail);

        return ResponseEntity.ok("User promoted to admin successfully");
    }

}
