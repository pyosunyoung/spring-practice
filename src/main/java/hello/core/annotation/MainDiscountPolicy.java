package hello.core.annotation;

import org.springframework.beans.factory.annotation.Qualifier;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
@Qualifier("mainDiscountPolicy") // qulifier에서 어디든 붙일 수 있게 복붙함 위 함수들
public @interface MainDiscountPolicy {

}
//@Qualifier("mainDiscountPolicy")이렇게 문자를 적으면 컴파일시 타입 체크가 안된다. 이것을 에노테이션으로 해결.
// Qualifier를 사용할 때 또 문자열 오류 @Qualifier("rrmainDiscountPolicy")가 이런식으로 날 수 있기 떄문에
// 이제 이건 @MainDisCountPolicy 이렇게 가져다 쓰기만 하면 끝 문자열 오류도 해결.
// 에노테이션은 웬만해선 스프링에 있는거 쓰면 좋지만 이런 것들은 문자열 오류나 타입체크 관련해서