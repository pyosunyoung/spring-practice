package hello.core.lifecycle;

import ch.qos.logback.core.spi.LifeCycle;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
//implements InitializingBean,DisposableBean 초기화 콜백 인터페이스
public class NetworkClient {

    private String url;

    public NetworkClient() {
        System.out.println("생성자 호출, url = " + url);

    }

    public void setUrl(String url) {
        this.url = url;
    }
    //서비스 시작시 호출
    public void connect() {
        System.out.println("connect" + url);
    }

    public void call(String message){
        System.out.println("call" + url + "message = " + message);
    }

    //서비스 종료시 호출
    public void disconnect() {
        System.out.println("close" + url);
    }

    //빈 등록 초기화 메서드
    //PostConstruct, PreDestroy 걍 이 에노테이션 쓰면 됨. 빈 등록 초기화 끝.
    @PostConstruct
    public void init() throws Exception {
        //afterPropertiesSet() 이 함수는 의존관계 호출이 끝나면 이 함수를 실행시켜주겠다.
        System.out.println("NetworkClient.init");
        connect();
        call("초기화 연결 메시지");
    }

    @PreDestroy
    public void close() throws Exception {
        //destroy() 이 빈이 종료되었을 때 호출
        System.out.println("NetworkClient.close");
        disconnect();
    }
//    유일한 단점은 외부 라이브러리에는 적용하지 못한다는 것이다. 외부 라이브러리를 초기화, 종료 해야 하면 @Bean의 기능을 사용하자
//코드를 고칠 수 없는 외부 라이브러리를 초기화, 종료해야 하면 @Bean 의 initMethod사용하자.destroyMethod 를 사용하자.
    //아래는 implements InitializingBean,DisposableBean 초기화 콜백 인터페이스 구현채 단점 : 스프링 자체 코드에 의존 안씀 걍.
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        //afterPropertiesSet() 이 함수는 의존관계 호출이 끝나면 이 함수를 실행시켜주겠다.
//        System.out.println("afterPropertiesSet");
//        connect();
//        call("초기화 연결 메시지");
//    }
//
//    @Override
//    public void destroy() throws Exception {
//        //destroy() 이 빈이 종료되었을 때 호출
//        disconnect();
//    }
}
