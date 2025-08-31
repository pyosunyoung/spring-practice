package hello.core.lifecycle;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

public class BeanLifeCycleTest {
    @Test
    public void lifeCycleTest() {
        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(LifeCycleConfig.class);
        NetworkClient bean = ac.getBean(NetworkClient.class);
        ac.close();
    }

    @Configuration
    static class LifeCycleConfig { //destroyMethod의 기본값은 (inferred) 추론임 그래서 close, shutdown라는 이름의 메서드를 자동호출해줌.
//        @Bean(initMethod = "init", destroyMethod = "close") //빈 등록 초기화 메서드
        @Bean
        public NetworkClient networkClient() {
            NetworkClient networkClient = new NetworkClient();  //이상태에선 모두 URL정보가 없기 떄문에 NULL이 출력
            networkClient.setUrl("http://localhost:8080"); // 객체를 생성한 다음 설정 즉 연결 후 설정.
            return networkClient; // 스프링 빈의 다음 라이프사이클을 지원 : 객체 생성 => 의존관계 주입, ///생성자 주입은 애초에 생성된 동시에 해서 그건 에외
        } // 초기화는 외부와 연결할 때 의존과계 주입이 모두 완료되고 난 다음에 초기화해야함. 근데 의존관계 주입이 모두 완료된시점은 어케알지?
    } // 스프링은 의존관계 주입이 완료되어지면 콜백 메서드를 통해 초기화 시점을 알려줌., 스프링 컨테이너 종료시 소멸 콜백도 줌.
} // **스프링 컨테이너 생성 => 스프링 빈 생성=>의존관계 주입=>초기화 콜백=>사용=>소멸전 콜백=> 스프링 종료
// 객체 생성과 초기화는 분리하자. 단일 책임 원칙에 의해서, 객체는 객체 생성에 책임. 초기화는 이렇게 생성된 값들을 활용해서 외부 커넥션에 연결