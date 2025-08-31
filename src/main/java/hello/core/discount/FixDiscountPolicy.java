package hello.core.discount;

import hello.core.member.Grade;
import hello.core.member.Member;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
//@Qualifier("fixDiscountPolicy") 빈 여러개일 시 지정, 사용하는 impl에서 타입 앞에 qualifer해당이름 붙이면 됨.
public class FixDiscountPolicy implements DiscountPolicy {

    private int discountFixAmount = 1000;//1000원 할인

    @Override
    public int discount(Member member, int price) {
        if(member.getGrade() == Grade.VIP){
            return discountFixAmount;
        } else {
            return 0;
        }
    }
}
