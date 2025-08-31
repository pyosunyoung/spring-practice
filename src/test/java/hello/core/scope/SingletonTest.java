package hello.core.scope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import static org.assertj.core.api.Assertions.*;
public class SingletonTest {
    @Test
    void singletonBeanFind(){
        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(SingletonBean.class);
        SingletonBean bean1 = ac.getBean(SingletonBean.class);
        SingletonBean bean2 = ac.getBean(SingletonBean.class);
        System.out.println(bean1);
        System.out.println(bean2);
        assertThat(bean1).isNotSameAs(bean2);

        ac.close();
    }

    @Scope("singleton")
    static class SingletonBean{ // 자동 컴포넌트 스캔 등록이 됨.
        @PostConstruct
        public void init(){
            System.out.println("SingletonBean.postConstruct");
        }

        @PreDestroy
        public void destory(){
            System.out.println("SingletonBean.preDestroy");
        }
    }
}
