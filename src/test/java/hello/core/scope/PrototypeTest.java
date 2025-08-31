package hello.core.scope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;

import static org.assertj.core.api.Assertions.assertThat;

public class PrototypeTest {

    @Test
    void prototypeBeanFind(){
        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(ProtoypeBean.class);
        System.out.println("find prototypeBean1");
        ProtoypeBean bean1 = ac.getBean(ProtoypeBean.class); // 빈 조회할 때 새로운 객체가 생성되어 init 호출
        System.out.println("find prototypeBean2");
        ProtoypeBean bean2 = ac.getBean(ProtoypeBean.class); // 이떄 새로운 객체가 생성되어 init 호출
        System.out.println("prototypeBean1 = " + bean1);
        System.out.println("prototypeBean2 = " + bean2);
        assertThat(bean1).isNotSameAs(bean2); // 서로 다른 객체임.

        ac.close(); // 스프링 컨테이너가 프로토 타입을 만들고 버려서 종료 메서드가 호출은 x
    }

    @Scope("prototype")
    static class ProtoypeBean{ // 자동 컴포넌트 스캔 등록이 됨.
        @PostConstruct
        public void init(){
            System.out.println("SingletonBean.postConstruct");
        }

        @PreDestroy
        public void destory(){
            System.out.println("SingletonBean.preDestroy");
        }
    }
}
