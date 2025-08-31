package hello.core.singleton;

import hello.core.AppConfig;
import hello.core.member.MemberRepository;
import hello.core.member.MemberServiceImpl;
import hello.core.order.OrderServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ConfigurationSingletonTest {
    @Test
    void configurationTest(){
        ApplicationContext ac  = new AnnotationConfigApplicationContext(AppConfig.class);

        MemberServiceImpl memberService = ac.getBean("memberService", MemberServiceImpl.class);
        OrderServiceImpl orderService = ac.getBean("orderService", OrderServiceImpl.class);
        MemberRepository memberRepository = ac.getBean("memberRepository", MemberRepository.class);

        MemberRepository memberRepository1 = memberService.getMemberRepository();
        MemberRepository memberRepository2 = orderService.getMemberRepository();
        System.out.println("member" + memberRepository1);
        System.out.println("order" + memberRepository2);
        System.out.println("memberRepository" + memberRepository);

        Assertions.assertEquals(memberRepository, memberRepository1);
        //3개의 스프링 빈 모두가 동일함.
//        스프링 컨테이너가 각각 @Bean을 호출해서 스프링 빈을 생성한다. 그래서
//        총 3번이 호출되어야 하는 것 아닐까?
// `
//        memberRepository()
//        1. 스프링 컨테이너가 스프링 빈에 등록하기 위해 @Bean이 붙어있는
//        는 다음과 같이 memberRepository()
// `
// `
//        2. memberService() 로직에서
//        3. orderService() 로직에서
//        memberRepository()
// `
// `
//        memberRepository()
//        호출
//                호출
    }
    @Test
    void configurationDeep(){
        ApplicationContext ac  = new AnnotationConfigApplicationContext(AppConfig.class);
        AppConfig appConfig = ac.getBean(AppConfig.class);

        System.out.println(appConfig);
    }
}
