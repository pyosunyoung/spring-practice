//package hello.core.autowired;
//
//import hello.core.member.Member;
//import jakarta.annotation.Nullable;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//
//import java.util.Optional;
//
//public class AutowiredTest {
//
//    @Test
//    void AutowiredOption(){
//        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(TestBean.class); // 스프링빈 등록됨
//    }
//
//    static class TestBean{
//
//        @Autowired(required = false)// 자동 주입 대상이 없다면? 의존관계가 없으면 이 메서드 자체가 호출이 안됨.
//        public void setNoBean1(Member noBean1) {
//            System.out.println(noBean1);
//        }
//
//        @Autowired
//        public void setNoBean2(@Nullable Member noBean2) { // null이여도 호출가능하게 해줄 수 있음
//            System.out.println(noBean2); // 값 null로 호출
//        }
//
//        @Autowired
//        public void setNoBean3(Optional<Member> Member noBean3) { // 스프링 빈이 없으면 값이 optional.empty이 호출
//            System.out.println(noBean3); // optional은 null이어도 optional.empty값을 넣어줌, 값이 있으면 그 값을 넣어줌.
//        }
//    }
//}
