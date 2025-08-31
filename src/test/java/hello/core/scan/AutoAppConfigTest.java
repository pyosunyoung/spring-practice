package hello.core.scan;

import hello.core.AutoAppConfig;
import hello.core.member.MemberSerivce;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.assertj.core.api.Assertions.*;

public class AutoAppConfigTest {

    @Test
    void basicScan(){
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AutoAppConfig.class);

        MemberSerivce bean = context.getBean(MemberSerivce.class);
        assertThat(bean).isInstanceOf(MemberSerivce.class);
    }
}
