package hello.core.beanfind;

import hello.core.AppConfig;
import hello.core.member.MemberSerivce;
import hello.core.member.MemberServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.assertj.core.api.Assertions.*;

public class ApplicationContextBasicFindTest {

    AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(AppConfig.class);

    @Test
    @DisplayName("빈 이름으로 조회")
    void findBeanByName() {
        MemberSerivce memberService = ac.getBean("memberService", MemberSerivce.class);
        assertThat(memberService).isInstanceOf(MemberSerivce.class);

    }

    @Test
    @DisplayName("이름없이 타입으로만 조회")
    void findBeanByType() {
        MemberSerivce memberService = ac.getBean(MemberSerivce.class);
        assertThat(memberService).isInstanceOf(MemberSerivce.class);

    }

    @Test
    @DisplayName("구체 타입으로 조회") // 인터페이스로 안적어도 ㄱㅊ지만 이건 구체에 의존한것이기 때문에 좋진않다.
    void findBeanByName2() {
        MemberServiceImpl memberService = ac.getBean("memberService", MemberServiceImpl.class);
        assertThat(memberService).isInstanceOf(MemberServiceImpl.class);

    }

    @Test
    @DisplayName("빈이름으로 조회")
    void findBeanByNameX(){
//        MemberSerivce xxx = ac.getBean("xxx", MemberSerivce.class);
        Assertions.assertThrows(NoSuchBeanDefinitionException.class, () -> ac.getBean("xxx",MemberSerivce.class));
        //오른쪽에 있는 저 예외가 실행되어지면 왼쪽에 있는 예외가 실행되어지면 됨.
    }   //() ->는 람다식.
}
