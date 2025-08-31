package hello.core.order;

import hello.core.AppConfig;
import hello.core.member.Grade;
import hello.core.member.Member;
import hello.core.member.MemberSerivce;
import hello.core.member.MemberServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderServiceTest {
    MemberSerivce memberSerivce;
    OrderService orderService;
//    MemberSerivce memberSerivce = new MemberServiceImpl();
//    OrderService orderService = new OrderServiceImpl();

    @BeforeEach // 이건 테스트 실행을 하기 전에 appconfig를 만들고 그담에 memberservice를 저기 위에 할당을 해주는 로직.
    public void beforeEach(){
        AppConfig appConfig = new AppConfig();
        memberSerivce = appConfig.memberService();
        orderService = appConfig.orderService();
    }

    @Test
    void createOrder() {
        Long memberId = 1L;
        Member member = new Member(memberId, "memberA", Grade.VIP);
        memberSerivce.join(member);

        Order order = orderService.createOrder(memberId, "itemA", 10000);
        Assertions.assertEquals(memberId, order.getMemberId());
    }






}
