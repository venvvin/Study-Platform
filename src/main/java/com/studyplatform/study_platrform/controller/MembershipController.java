package com.studyplatform.study_platrform.controller;

import com.studyplatform.study_platrform.model.Membership;
import com.studyplatform.study_platrform.model.MemberRole;
import com.studyplatform.study_platrform.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/groups/{groupId}/memberships")
public class MembershipController {
    @Autowired
    private MembershipRepository membershipRepository;

    @GetMapping
    public List<Membership> getGroupMemberships(@PathVariable Long groupId) {
        return membershipRepository.findByGroupId(groupId);
    }

    @PostMapping
    public ResponseEntity<Membership> createMembership(@PathVariable Long groupId, @RequestBody Membership membership) {
        membership.setGroupId(groupId);
        if (membership.getRole() == null) {
            membership.setRole(MemberRole.MEMBER);
        }
        if (membership.getJoinedAt() == null) {
            membership.setJoinedAt(LocalDateTime.now());
        }
        Membership saved = membershipRepository.save(membership);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<Membership> updateMembershipRole(@PathVariable Long groupId, @PathVariable Long userId, @RequestParam MemberRole role){
        Membership membership = membershipRepository.findByUserIdAndGroupId(userId, groupId);
        if (membership == null) {
            return ResponseEntity.notFound().build();
        }
        membership.setRole(role);
        Membership saved = membershipRepository.save(membership);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteMembership(@PathVariable Long groupId, @PathVariable Long userId){
        Membership membership = membershipRepository.findByUserIdAndGroupId(userId, groupId);
        if (membership == null) {
            return ResponseEntity.notFound().build();
        }
        membershipRepository.delete(membership);
        return ResponseEntity.noContent().build();
    }
}
