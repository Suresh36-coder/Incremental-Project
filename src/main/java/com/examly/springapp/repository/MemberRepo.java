package com.examly.springapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Member;
import java.util.*;
@Repository
public interface MemberRepo extends JpaRepository<Member, Long> {
    public List<Member> findByPhone(String phone);
    public List<Member> findByEmail(String email);
}
