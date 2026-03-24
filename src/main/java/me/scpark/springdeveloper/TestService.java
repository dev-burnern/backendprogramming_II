package me.scpark.springdeveloper;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestService {

    private final TestRepository memberRepository;

    public TestService(TestRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAllByOrderByIdDesc();
    }

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }
}