package hello.core;

import hello.core.discount.DiscountPolicy;
import hello.core.discount.FixDiscountPolicy;
import hello.core.discount.RateDiscountPolicy;
import hello.core.member.MemberRepository;
import hello.core.member.MemberSerivce;
import hello.core.member.MemberServiceImpl;
import hello.core.member.MemoryMemberRepository;
import hello.core.order.OrderService;
import hello.core.order.OrderServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//이렇게 리팩토링 해주면 각 함수마다 역할이 보여지고, 어떤 의존관계인지도 잘 보여지게 그리고 memberRepository 중복까지 제거가됨.
@Configuration // 스프링으로 이젠 DI를 구현해보자. // CONFIGURATION은 이런 구성 정보? 설정 정보를 설정해주는 것
public class AppConfig {
    //AppConfig 모든것 연결시켜주는? 파일 추상화만 의존가능하게 코딩.

    //@bean memberService => new MemoryMemberRepositor()
    //@bean orderService => new MemoryMemberRepositor()
    //예상 출력 순서
//    call AppConfig.memberService
//    call AppConfig.memberRepository
//    call AppConfig.memberRepository
//    call AppConfig.orderService
//    call AppConfig.memberRepository
// 실제 출력 순서 이것이 바로 스프링 컨테이너(memberRepository가 한번만 호출됨) 싱글톤 보장해줌.
//    call AppConfig.memberService
//    call AppConfig.memberRepository
//    call AppConfig.orderService
    // => 이렇게 나온 이유는 @configuration떄문임 이것을 제거하고 돌려보면 위 예상 출력 순서 처럼 하나하나 인스턴스 생성해서 공유가 X 싱글톤이 해제됨.
    @Bean // BEAN이라고 적어주면 이것이 스프링 컨테이너에 등록이 됨.
    public MemberSerivce memberService(){
        System.out.println("AppConfig.memberService");
        return new MemberServiceImpl(memberRepository()); // 의존관계를 외부에서 넣어준 느낌.

    } // 이것을 DI(Dependency Injection) 우리말로 의존관계 주입이라고 한다.

    @Bean
    public MemberRepository memberRepository() {
        System.out.println("AppConfig.memberRepository");
        return new MemoryMemberRepository();
    }

    @Bean
    public OrderService orderService(){
        System.out.println("AppConfig.orderService");
        return new OrderServiceImpl(memberRepository(), discountPolicy());
    }
    //appconfig파일은 구현 객체를 생성하고, 생성한 객체 인스턴스의 참조를 생성자를 통해서 주입(연결)시켜줌.

    @Bean
    public DiscountPolicy discountPolicy(){ //여긴 메서드, 리턴 타입을 보면 역할 파악 가능.
//        return new FixDiscountPolicy(); // 구현 클래스
        return new RateDiscountPolicy(); // 구현 클래스를 바꿔주고 싶으면 appconfig 여기서만 바꿔주면 됨.

    }
}
