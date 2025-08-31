package hello.core.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS) // proxyMode = ScopedProxyMode.TARGET_CLASS가짜로 만듬
public class MyLogger { // 로그를 출력하기 위한 클래스 이 빈은 http 요청 당 하나씩 생성, 요청이 끝나는 시점.
 // 빈이 생성되어지는 시점에 annot이때 생성.
    private String uuid;
    private String requestURL; //중간에 세팅되어지도록 세팅

    public void setRequestURL(String requestURL) {
        this.requestURL = requestURL;
    }

    public void log(String message) {
        System.out.println("[" + uuid + "]" + "[" + requestURL + "] " + message);
    }

    @PostConstruct
    public void init() { //uuid를 생성시켜서 다른 클라이언트와 구분하기 위함.
        uuid = UUID.randomUUID().toString();
        System.out.println("[" + this.uuid + "] request scope bean create:" + this);// 유일한 아이디
    }

    @PreDestroy
    public void close(){ // request 스코프가 소멸이 됨.
        System.out.println("[" + uuid + "] request scope bean close:" + this);
    }


}
