package com.armees.Armees.Member;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByPublished(boolean published);
    List<Member> findByTitleContaining(String title);
}
