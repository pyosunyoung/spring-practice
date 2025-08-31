package hello.core.order;

import hello.core.discount.DiscountPolicy;

import hello.core.member.Member;
import hello.core.member.MemberRepository;
import hello.core.member.MemoryMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
//@RequiredArgsConstructor // 이게 어기 생성자 저 의존성 생성자 저거있죠? 그대로 만들어줌.
public class OrderServiceImpl implements OrderService {
    private final MemberRepository memberRepository;
    private final DiscountPolicy discountPolicy;

//    @Autowired
    public OrderServiceImpl(MemberRepository memberRepository, DiscountPolicy discountPolicy) {
        this.memberRepository = memberRepository;
        this.discountPolicy = discountPolicy;
    } //@RequiredArgsConstructor  이거 떄문에 이 부분 생략해줄 수 있음. 이걸 많이 사용함. 저기 의존관계 추가만 해주면 됨. private final저거 있지?

//    @Autowired 밑 두개가 수정자 주입.
//    public void setMemberRepository(MemberRepository memberRepository) {
//        this.memberRepository = memberRepository;
//    }
//    @Autowired
//    public void setDiscountPolicy(DiscountPolicy discountPolicy) {
//        this.discountPolicy = discountPolicy;
//    }
//
    //    private final DiscountPolicy discountPolicy = new FixDiscountPolicy();
//    private final RateDiscountPolicy discountPolicy = new RateDiscountPolicy();
    //오더서비스임플은 discountpolicy뿐만 아니라 이것의 구현체인 fix, ratediscountPolicy 추상, 구체 둘다에 의존하는 문제점.
    // 이것은 DIP를 위반한 것이다. 인터페이스만을 의존하게 바꿔주자. 위참고.
    @Override
    public Order createOrder(Long memberId, String itemName, int itemPrice) { // 주문 생성
        Member member = memberRepository.findById(memberId);
        int discountPrice = discountPolicy.discount(member, itemPrice);

        return new Order(memberId, itemName, itemPrice, discountPrice);
    }

    //테스트 용도
    public MemberRepository getMemberRepository() {
        return memberRepository;
    }
}
