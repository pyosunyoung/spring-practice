package hello.core.singleton;

import hello.core.AppConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;

import static org.junit.jupiter.api.Assertions.*;
import org.assertj.core.api.Assertions;
class StatefulServiceTestTest {
    @Test
    void statefulServiceSingleton(){
        ApplicationContext ac = new AnnotationConfigApplicationContext(TestConfig.class);
        StatefulServiceTest bean1 = ac.getBean(StatefulServiceTest.class);
        StatefulServiceTest bean2 = ac.getBean(StatefulServiceTest.class);

        //ThreadA : A사용자 10000원 주문
        bean1.order("userA", 10000);
        //ThreadB : B사용자 10000원 주문
        bean2.order("userB", 20000);

        int userAprice = bean1.order("userA", 10000);
        int userBprice = bean2.order("userB", 20000);
        System.out.println("userAprice: " + userAprice); // 이렇게 해야지 만원으로 출력됨 무상태로 설계해야함.
        //ThreadA: 사용자 a 주문 금액 조회
//        int price = bean1.getPrice();
//        System.out.println(price); // 2만원이나옴 원하는 금액은 1임. 왜냐 어차피 인스턴스는 같은 애를 써서 결국 마지막에 넣은 2만원이 나옴.,
//        Assertions.assertThat(bean1.getPrice()).isEqualTo(20000); // true
        //이렇게 공유되어지면 userA는 만원만 결제해야하는데 2만원으로 결제되어지는 심각한 오류가 발생할 수 있음.

    }

    static class TestConfig{

        @Bean
        public StatefulServiceTest test(){
            return new StatefulServiceTest();

        }
    }

}