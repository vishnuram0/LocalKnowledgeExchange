package com.example.localKnowledgeExchange.repo;

import com.example.localKnowledgeExchange.entity.Community;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunityRepo extends JpaRepository<Community,Long> {
}
