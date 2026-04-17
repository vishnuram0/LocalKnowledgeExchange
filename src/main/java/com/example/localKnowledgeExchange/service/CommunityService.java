package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.dto.CommunityRequest;
import com.example.localKnowledgeExchange.entity.Community;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.CommunityRepo;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CommunityService {
    private final CommunityRepo communityRepo;
    private  final UserRepo userRepo;
    public Community createCommunity(CommunityRequest request,String creatorEmail){
        Users creator =userRepo.findByEmail(creatorEmail).
                orElseThrow(()->new RuntimeException("user not found"));
        Set<Users> members=new HashSet<>();
        members.add(creator);
        Set<Users> admins = new HashSet<>();
        admins.add(creator);
        Community community=Community.builder().
                name(request.getName()).
                domain(request.getDomain())
                .city(request.getCity())
                .createdBy(creator).
                members(members).admins(admins)
                .build();


        return communityRepo.save(community);
    }
    public Community joinCommunity(long communityId,String userEmail){
        Users users=userRepo.findByEmail(userEmail)
                .orElseThrow(()->new RuntimeException("user not found"));

        Community community=communityRepo.findById(communityId)
                .orElseThrow(()->new RuntimeException("community not found"));
        if(community.getMembers()==null){
            community.setMembers(new HashSet<>());
        }
        community.getMembers().add(users);
        return communityRepo.save(community);
    }
    public List<Community> getAllCommunities() {
        return communityRepo.findAll();
    }

    public Set<Users> getCommunityMembers(Long communityId) {
        Community community = communityRepo.findById(communityId)
                .orElseThrow(() -> new RuntimeException("Community not found"));
        return community.getMembers();
    }
    public boolean isCommunityAdmin(Long communityId, String userEmail) {
        Users user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Community community = communityRepo.findById(communityId)
                .orElseThrow(() -> new RuntimeException("Community not found"));

        return community.getAdmins().contains(user);
    }

    // Remove a member (admin-only)
    public void removeUserFromCommunity(Long communityId, Long userId, String adminEmail) {
        if (!isCommunityAdmin(communityId, adminEmail)) {
            throw new RuntimeException("You are not an admin of this community");
        }

        Community community = communityRepo.findById(communityId)
                .orElseThrow(() -> new RuntimeException("Community not found"));
        Users user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        community.getMembers().remove(user);
        communityRepo.save(community);
    }

    // Optional: Add co-admin
    public void addAdminToCommunity(Long communityId, Long userId, String adminEmail) {
        if (!isCommunityAdmin(communityId, adminEmail)) {
            throw new RuntimeException("You are not an admin of this community");
        }

        Community community = communityRepo.findById(communityId)
                .orElseThrow(() -> new RuntimeException("Community not found"));
        Users user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        community.getAdmins().add(user);
        communityRepo.save(community);
    }


}
