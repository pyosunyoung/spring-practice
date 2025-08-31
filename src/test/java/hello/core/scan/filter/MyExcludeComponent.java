package hello.core.scan.filter;

import java.lang.annotation.*;

@Target(ElementType.TYPE)// type이면 클래스에 붙음
@Retention(RetentionPolicy.RUNTIME)
@Documented
//MyExcludeComponent붙은 것은 컴포넌트 스캔에 제외.
public @interface MyExcludeComponent {


}
