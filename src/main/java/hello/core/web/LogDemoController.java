package hello.core.web;

import hello.core.common.MyLogger;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequiredArgsConstructor // 생성자에 자동 의존 주입되어지는 기능.
public class LogDemoController {

    private final LogDemoService logDemoService;
//    private final ObjectProvider<MyLogger> myLoggerProvider;//프로바이드
    private final MyLogger myLogger; //프록시
    @RequestMapping("log-demo")
    @ResponseBody //화면이 없어서 문자 바로 반환하기 위해 이거 사용.
    public String logDemo(HttpServletRequest request) { // httprequest정보를 받을 수 있음
        String requestURL = request.getRequestURL().toString();
//        MyLogger myLogger = myLoggerProvider.getObject(); // 이떄 이 request Bean이 만들어짐.
        System.out.println("myLogger = " + myLogger.getClass()); // v프록시는 가짜 클래스를 생성하고
        //스프링 컨테이너에도 가짜 프록시 객체를 등록함.의존관계 주입도 가짜 프록시 객체가 주입됨.
        //가짜 프록시 객체는 원본 클래스를 상속받아서 만들어진 것이라 원본인지 아닌지 모르게 동일하게 사용 가능.
        myLogger.setRequestURL(requestURL); // 이때 진짜 mylogger클래스를 찾아서 주입시킴 가짜를 우선 실행시키고 기능을 주입시킬 때 진짜를 가져오는 느낌인듯

        myLogger.log("controller test");
        logDemoService.logic("testId");
        return "ok";
    }
}
