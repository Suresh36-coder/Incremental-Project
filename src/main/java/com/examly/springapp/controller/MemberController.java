package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController 
{
    private final MemberService memberserv;
    public MemberController(MemberService memberserv){
        this.memberserv=memberserv;
    }
    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member){
        return ResponseEntity.status(201).body(memberserv.addMember(member));
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers(){
        return ResponseEntity.status(200).body(memberserv.getAllMembers());
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long memberId){
        return ResponseEntity.status(200).body(memberserv.getMemberById(memberId));
    }

    @PutMapping("/{memberId}")
    public ResponseEntity<Member> updateMember(@RequestBody Member member, @PathVariable Long memberId){
        return ResponseEntity.status(200).body(memberserv.updateMember(member,memberId));
    }

    @GetMapping("/phone/{phoneNumber}")
    public ResponseEntity<?> getMembersByPhone(@PathVariable String phoneNumber){
        List<Member> membersByPhone=memberserv.getMembersByPhone(phoneNumber);
        if(membersByPhone.isEmpty())
            return ResponseEntity.status(204).body("No member found with phone: "+phoneNumber);
        return ResponseEntity.ok(membersByPhone);

    }

    @GetMapping("/email/{email}")
    public  ResponseEntity<List<Member>> getMembersByEmail(@PathVariable String email){
        return ResponseEntity.ok(memberserv.getMembersByEmail(email));
    }

    
        
    
    
}
