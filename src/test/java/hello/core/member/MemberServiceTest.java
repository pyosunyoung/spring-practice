package hello.core.member;

import hello.core.AppConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MemberServiceTest {

    MemberSerivce memberService;

//    MemberSerivce memberService = new MemberServiceImpl(); //이것도 appconfig이후 코드로 변경해줘야힘.
   @BeforeEach // 이건 테스트 실행을 하기 전에 appconfig를 만들고 그담에 memberservice를 저기 위에 할당을 해주는 로직.
   public void beforeEach(){
       AppConfig appConfig = new AppConfig();
       memberService = appConfig.memberService();
   }



    @Test
    void join(){
        //given
        Member member = new Member(1L, "memberA", Grade.VIP);
        //when
        memberService.join(member);
        //then
        Member findMember = memberService.findMember(1L);

        Assertions.assertEquals(member, findMember);
    }
}
