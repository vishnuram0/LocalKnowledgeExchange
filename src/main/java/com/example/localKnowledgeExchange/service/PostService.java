package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.dto.PostRequest;
import com.example.localKnowledgeExchange.dto.PostResponse;
import com.example.localKnowledgeExchange.entity.Community;
import com.example.localKnowledgeExchange.entity.Notification;
import com.example.localKnowledgeExchange.entity.Post;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.CommunityRepo;
import com.example.localKnowledgeExchange.repo.NotificationRepository;
import com.example.localKnowledgeExchange.repo.PostRepository;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepo userRepo;
    private final CommunityRepo communityRepo;
    private final FileStorageService fileStorageService;

    private final NotificationRepository notificationRepository;

    public PostResponse createPost(Long communityId, String userEmail, String content,MultipartFile file){
        Users auhtor=userRepo.findByEmail(userEmail).orElseThrow(()-> new RuntimeException("user not found"));
        Community community=communityRepo.findById(communityId).orElseThrow(
                ()-> new RuntimeException("community not found")
        );
        String fileUrl = null;
        if (file != null && !file.isEmpty()) {
            fileUrl = fileStorageService.saveFile(file);
        }

        Post post=Post.builder().content(content)
                .fileUrl(fileUrl)
                .author(auhtor)
                .community(community)
                .createdAt(LocalDateTime.now())
                .build();

        Post saved=postRepository.save(post);
        community.getMembers().stream()
                .filter(member -> !member.getId().equals(auhtor.getId()))
                .forEach(member -> {
                    Notification notification = Notification.builder()
                            .message("New post in " + community.getName() + " by " + auhtor.getUsername())
                            .isRead(false)
                            .recipient(member)
                            .createdAt(LocalDateTime.now())
                            .build();
                    notificationRepository.save(notification);
                });
        return PostResponse.builder()
                .id(saved.getId())
                .content(saved.getContent())
                .fileUrl(saved.getFileUrl())
                .authorName(saved.getAuthor().getUsername())
                .communityName(saved.getCommunity().getName())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    public Page<PostResponse> getPosts(Long communityId,int page,int size){
        Pageable pageable= PageRequest.of(page,size);
        return postRepository.findByCommunityId(communityId,pageable)
                .map(post -> PostResponse.builder()
                        .id(post.getId())
                        .content(post.getContent())
                        .fileUrl(post.getFileUrl())
                        .authorName(post.getAuthor().getUsername())
                        .communityName(post.getCommunity().getName())
                        .createdAt(post.getCreatedAt())
                        .build());

    }




}
