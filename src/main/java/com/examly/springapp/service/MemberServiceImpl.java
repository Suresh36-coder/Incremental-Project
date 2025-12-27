package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberServiceImpl implements MemberService{
    private final MemberRepo memberrepo;
    public MemberServiceImpl(MemberRepo memberrepo){
        this.memberrepo=memberrepo;
    }
    public Member addMember(Member member){
        return memberrepo.save(member);
    }

    public List<Member> getAllMembers(){
        return memberrepo.findAll();
    }
    public Member getMemberById(Long memberId){
        return memberrepo.findById(memberId).orElse(null);
    }

    public Member updateMember(Member member,Long memberId){
        Member toBeUpdated=getMemberById(memberId);
        if(toBeUpdated==null)
            return null;
        
        toBeUpdated.setName(member.getName());
        toBeUpdated.setPhone(member.getPhone());
        toBeUpdated.setEmail(member.getEmail());

        return memberrepo.save(toBeUpdated);
        
    }

    public List<Member> getMembersByPhone(String phone){
        return memberrepo.findByPhone(phone);
    }

    public List<Member> getMembersByEmail(String email){
        return memberrepo.findByEmail(email);
    }

      

}