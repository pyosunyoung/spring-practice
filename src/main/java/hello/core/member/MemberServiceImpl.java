package hello.core.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MemberServiceImpl implements MemberSerivce{
    //구현체를 의존하면 안됨. 추상화 구체화를 모두 의존하면안됨. 즉 추상화만 의존해야함.
//    private final MemberRepository memberRepository = new MemoryMemberRepository(); //이건 현재 배우가 직접 배우를 섭외하는 느낌임 배우는 배우 그 배역에 맞는 연기만 해야함.
    private final MemberRepository memberRepository;
    // 이렇게 생성자를 만들어서 바꿔주면 저기 생성자를 통해  memberRepository에 어떤 것이 들어갈지 생성자를 통해서 확정됨.
    @Autowired // 자동 의존관계 주입. (getBean(MemberRepositoy.class) 이런 느낌임
    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public void join(Member member) {
        memberRepository.save(member);
    }

    @Override
    public Member findMember(long memberId) {
        return memberRepository.findById(memberId);
    }

    //테스트 용도
    public MemberRepository getMemberRepository() {
        return memberRepository;
    }
}
