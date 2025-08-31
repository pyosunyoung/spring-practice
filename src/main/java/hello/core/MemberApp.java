package hello.core;

import hello.core.member.Grade;
import hello.core.member.Member;
import hello.core.member.MemberSerivce;
import hello.core.member.MemberServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MemberApp {
    public static void main(String[] args) {
//        AppConfig appConfig = new AppConfig();
//        MemberSerivce memberService = appConfig.memberService(); // 이제는 이렇게 appconfig에서 바꿔줌.


        //스프링으로 코드 변경
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
        // 이렇게 해야 AppConfig의 환경 구성 설정 정보들을 가지고 @bean붙은 것을 스프링컨테이너에 객체 생성해서 관리해줄 수 있음.
        MemberSerivce memberService = applicationContext.getBean("memberService", MemberSerivce.class);
        // name은 메서드 이름으로 등록되어서 이름 넣어주어주고, 타입을 꺼내서 사용 타입은 멤버 서비스이다.
        // applicationContext가 스프링 컨테이너임 그리고 인터페이스이고, annotaion~~는 그의 구현체임.
        Member member = new Member(1L, "memberA", Grade.VIP);
        memberService.join(member);

        Member findMember = memberService.findMember(member.getId());
        System.out.println(findMember.getName());
        System.out.println(member.getName());
    }
}
