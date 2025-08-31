package hello.core.scope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;

import java.security.Provider;

import static org.assertj.core.api.Assertions.*;
public class SingletonWithPrototypeTest1 {

    @Test
    void prototypeFind(){
        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(ProtoypeBean.class);
        ProtoypeBean bean1 = ac.getBean(ProtoypeBean.class);
        bean1.addCount();
        assertThat(bean1.getCount()).isEqualTo(1);

        ProtoypeBean bean2 = ac.getBean(ProtoypeBean.class);
        bean2.addCount();
        assertThat(bean2.getCount()).isEqualTo(1); // 둘다 새로운 객체를 생성하기 때문에 1이 나올것
    }

    @Test
    void singletonClientUsePrototype(){
        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(ProtoypeBean.class, ClientBean.class);
        ClientBean clientBean1 = ac.getBean(ClientBean.class);
        int count1 = clientBean1.logic();
        assertThat(count1).isEqualTo(1);

        ClientBean clientBean2 = ac.getBean(ClientBean.class);
        int count2 = clientBean2.logic();
        assertThat(count2).isEqualTo(1);
    }

    @Scope("singleton")
    static class ClientBean {
//        private final ProtoypeBean bean; // 이미 생성 시점에 주입된 프로토 타입 빈을 사용
        //즉 스프링 컨테이너에서 주입을 받을 때 마다
//        여기서 중요한 점이 있는데, clientBean이 내부에 가지고 있는 프로토타입 빈은 이미 과거에 주입이 끝난 빈이
//        다. 주입 시점에 스프링 컨테이너에 요청해서 프로토타입 빈이 새로 생성이 된 것이지, 사용 할 때마다 새로 생성되
//        는 것이 아니다!
        // 근데 주입 시점에만 새로 생성하는 것이 아니라, 사용할 떄 마다 새로 생성되어지게 어케 해볼까? => provider로 확인

        @Autowired
        private ObjectProvider<ProtoypeBean> prototypeBeanProvider; // 이렇게 사용할 때 마다 새로 생성
//          private Provider<ProtoypeBean> protoypeBeanProvider;
//        @Autowired //여기서 prototype에 만들어진 bean을 던져줌
//        public ClientBean(ProtoypeBean bean) {
//            this.bean = bean;
//        }

        public int logic(){
            ProtoypeBean bean = prototypeBeanProvider.getObject(); // getObject를 호출하면 새로운 프로토타입 빈을 생성
//            ProtoypeBean bean = protoypeBeanProvider.get();
            bean.addCount();
            return bean.getCount();
        }
    }

    @Scope("prototype")
    static class ProtoypeBean {
        private int count = 0;

        public void addCount(){
            count++;
        }

        public int getCount(){
            return count;
        }

        @PostConstruct
        public void init(){
            System.out.println("ProtoypeBean init" + this); // 나의 참조값 확인
        }
        @PreDestroy // 프로토 타입이라 종료 콜백 함수는 호출이 안됨.
        public void destroy(){
            System.out.println("ProtoypeBean destroy" + this);
        }
    }
}
