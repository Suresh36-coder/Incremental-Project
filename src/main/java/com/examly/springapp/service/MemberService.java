package com.examly.springapp.service;
import java.util.*;

import com.examly.springapp.model.Member;

public interface MemberService{
    public Member addMember(Member member);
    public List<Member> getAllMembers();
    public Member getMemberById(Long memberId);
    public Member updateMember(Member member,Long memberId);

    public List<Member> getMembersByPhone(String phone);

    public List<Member> getMembersByEmail(String email);

}