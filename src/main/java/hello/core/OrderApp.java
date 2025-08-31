package hello.core;

import hello.core.member.Grade;
import hello.core.member.Member;
import hello.core.member.MemberSerivce;
import hello.core.member.MemberServiceImpl;
import hello.core.order.Order;
import hello.core.order.OrderService;
import hello.core.order.OrderServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class OrderApp {
    public static void main(String[] args) {
//        AppConfig appConfig = new AppConfig();
//        MemberSerivce memberSerivce = appConfig.memberService(); // orderserivceimpl을 반환
//        OrderService orderService = appConfig.orderService(); //orderserivceimpl을 반환

//        MemberSerivce memberSerivce = new MemberServiceImpl(null);
//        OrderService orderService = new OrderServiceImpl(null, null);

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService orderService = applicationContext.getBean("orderService", OrderService.class);
        MemberSerivce memberSerivce = applicationContext.getBean("memberService", MemberSerivce.class);
        //스프링에서 들고오는 코드로 변경. getBean으로 가져옴.
        Long memberId = 1L;
        Member member = new Member(memberId, "memberA", Grade.VIP);
        memberSerivce.join(member);

        Order order = orderService.createOrder(memberId, "itemA", 20000);

        System.out.println(order);
        System.out.println(order.calculatePrice());

    }
}
