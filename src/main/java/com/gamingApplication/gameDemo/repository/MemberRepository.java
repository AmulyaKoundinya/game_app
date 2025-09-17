package com.gamingApplication.gameDemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.gamingApplication.gameDemo.model.Member;

public interface MemberRepository extends MongoRepository<Member,String> {
}