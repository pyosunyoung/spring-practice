package hello.core.beanfind;

import hello.core.AppConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ApplicationContextInfoTest {

    AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(AppConfig.class);

    @Test
    @DisplayName("모든 빈 출력하기")

    void findAllBeans() {
        String[] beanDefinitionNames = ac.getBeanDefinitionNames();
        for (String beanDefinitionName : beanDefinitionNames) {
            Object bean = ac.getBean(beanDefinitionName);
            System.out.println("name = " + beanDefinitionName + "object = " + bean); //beanDefinitionNam가 키, bean이 객체 value
        }
    }

    @Test
    @DisplayName("애플리케이션 빈 출력하기")

    void findApplicationBeans() {
        String[] beanDefinitionNames = ac.getBeanDefinitionNames();
        for (String beanDefinitionName : beanDefinitionNames) {
            BeanDefinition beanDefinition = ac.getBeanDefinition(beanDefinitionName); // getBeanDefinition //bean의 메타데이터 정보들을 가져옴

            if(beanDefinition.getRole() == BeanDefinition.ROLE_APPLICATION) {
                //beanDefinition.getRole() ROLE_APPLICATION은 스프링 내부가 아닌 내가 애플리케이션 개발하기위해 등록한 빈?
                //beanDefinition.getRole() ROLE_INFRASTRUCTURE 스프링이 내부에서 사용하는 빈
                Object bean = ac.getBean(beanDefinitionName);
                System.out.println("name = " + beanDefinitionName + "object = " + bean);
                //이렇게= 하면 쓸데없는 로그 빼고 필요한 bean만 print로 들고올 수 있음.
            }
        }
    }
}
