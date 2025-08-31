package hello.core.singleton;

import hello.core.AppConfig;
import hello.core.member.MemberSerivce;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.assertj.core.api.Assertions.*;
public class singletonTest {

    @Test
    @DisplayName("스프링 없는 순수한 DI 컨테이너")
    void pureContainer(){
        AppConfig appConfig = new AppConfig();
        // 1. 조회: 호출할 때 마다 객체를 생성
        MemberSerivce memberSerivce1 = appConfig.memberService();

        // 2. 조회: 호출할 때 마다 객체를 생성
        MemberSerivce memberSerivce2 = appConfig.memberService();

        //참조값이 다른 것을 확인
        System.out.println(memberSerivce1);
        System.out.println(memberSerivce2);

        //memberserivce1 != memberService2이 다르면 실행
        Assertions.assertThat(memberSerivce1).isNotSameAs(memberSerivce2);
        //이렇게 appconfig요청할 때 마다 객체를 새로 생성함
        // 이 문제 해결은 객체를 딱 1개만 생성하고 공유하도록 설계하면됨. static인가?
        // 똑같은 객체 인스턴스 생성을 2개 이상 생성하지 못하도록 막아보자.
    }

    @Test
    @DisplayName("싱글톤 패턴을 적용한 객체 사용")
    void singletonServiceTest(){
        SingletonService singletonService1 = SingletonService.getInstance();
        SingletonService singletonService2 = SingletonService.getInstance();
        System.out.println(singletonService1);
        // 이렇게 하면 또 다른 객체 생성 안하고 똑같은 인스턴스를 가져옴.
        System.out.println(singletonService2);

        assertThat(singletonService1).isSameAs(singletonService2);

        //same == 참조 비교
        //equal = 대충 비교
        //위에걸 다 만들필요 없음 . 싱글톤 패턴은 근데 스프링 컨테이너에서 자동으로 적용시켜줌.
        // 싱글톤 컨테이너 == 스프링 컨테이너
    }

    @Test
    @DisplayName("스프링 컨테이너와 싱글톤")
    void springContainer(){
        ApplicationContext ac = new AnnotationConfigApplicationContext(AppConfig.class);
        MemberSerivce memberSerivce1 = ac.getBean(MemberSerivce.class);
        MemberSerivce memberSerivce2 = ac.getBean(MemberSerivce.class);
        //스프링 컨테이너 에서 이렇게 자동으로 싱글톤 패턴을 적용시켜ㅕ줌.
        System.out.println(memberSerivce1);
        System.out.println(memberSerivce2);
        Assertions.assertThat(memberSerivce1).isSameAs(memberSerivce2);
    }
}
