package me.scpark.springdeveloper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MemberRepositoryTest {

    @Autowired
    MemberRepository memberRepository;

    @Test
    @Sql("/insert-members.sql")
    void getAllMembers() {
        // when
        List<Member> members = memberRepository.findAll();

        // 출력
        System.out.println("=== 전체 조회 ===");
        members.forEach(m ->
                System.out.println("id=" + m.getId() + ", name=" + m.getName())
        );

        // then
        assertThat(members.size()).isEqualTo(3);
    }

    @Test
    @Sql("/insert-members.sql")
    void getMembersById() {
        // when
        Member member = memberRepository.findById(2L).orElseThrow();

        // 출력
        System.out.println("=== ID 조회 ===");
        System.out.println("id=" + member.getId() + ", name=" + member.getName());

        // then
        assertThat(member.getName()).isEqualTo("B");
    }

    @Test
    @Sql("/insert-members.sql")
    void getMemberByName() {
        // when
        Member member = memberRepository.findByName("C").orElseThrow();

        // 출력
        System.out.println("=== 이름 조회 ===");
        System.out.println("id=" + member.getId() + ", name=" + member.getName());

        // then
        assertThat(member.getId()).isEqualTo(3L);
    }

    @DisplayName("레코드 삽입 테스트")
    @Test
    void saveMember(){
        // given
        Member m = new Member("scpark");

        // when : 레코드 삽입 테스트
        Member savedMember = memberRepository.save(m);
        // 1. Member 객체 m에 primary key인 id가 없으면 : insert into memeber(name) values("scpark");
        // 2. Member 객체 m에 primary key가 이미  설정되어 있으면 : update member set name = 'scpark' where id = 1;
        // save 메서드가 성공하면 set name = 'scpark' where id = 1;
        // 3. return new Member(부여된 id, "scpark");

        // then
        assertThat(savedMember.getId()).isNotNull(); // 삽입에 성공했는지 체크
        // MemberRepository의 findById()
        // 1. select * from member where id = :id
        // 2. return new Optional<member>(1L, "scpark");
        Long id = savedMember.getId();
        Optional<Member> result = memberRepository.findById(id);
        // select * from member where id = :id
        Member member = result.get();
        String name = member.getName();
        assertThat(name).isEqualTo("scpark");
//        assertThat(memberRepository.findById(saveMember.getId()).get().getName()).isEqualTo("scpark");
    }
    @DisplayName("2개의 레코드를 한 번에 삽입 하는 테스트")
    @Test
    void saveMembeers(){
        // given
        List<Member> members = List.of(new Member("HongGilDong"),
                new Member("Park Munsu"));

        //when
        memberRepository.saveAll(members);

        //then
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    @Sql("/insert-members.sql")
    @DisplayName("레코드 삭제 테스트")
    @Test
    void deleteAll(){
        // given
        // when
        memberRepository.deleteAll();

        // then
        assertThat(memberRepository.findAll().size()).isZero();
        // then
    }
    @Sql("/insert-members.sql")
    @DisplayName("업데이트 테스트")
    @Test
    void update(){
        // given
        Member member = memberRepository.findById(2L).get();
        // when
        member.changeName("scpark");

        // then
        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("scpark");
    }
}