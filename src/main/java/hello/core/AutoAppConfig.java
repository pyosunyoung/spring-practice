package hello.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
//        basePackages = "hello.core.member", // 이런식으로 컴포넌트 찾을 시작 위치를 설정해주고 하위 패키지까지 모두 탐색함. 모든 파일을 검색할 순 없잖아 ㅋ
//        basePackageClasses = AutoAppConfig.class, // 지정한 클래스의 패키지를 탐색 시작 위치로 지정
        // 아무것도 안붙히면 ComponentScan이 붙은 설정 정보 클래스의 패키지가 시작 위치가 됨.
        // 설정 방법은 설정 정보 클래스의 위치를 프로젝트 최상단에 두는 것이 좋음. 예를 들어 이 AutoAppConfig를 최상단에 배치 루트 위치에 배치
        excludeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = Configuration.class)

//컴포넌트 스캔을 사용하면 @Configuration 이 붙은 설정 정보도 자동으로 등록됨. 실무에선 저거 제외 안함. 단지 예제 코드 확보를 위함임.
        // 스프링 빈으로 제외시킬 것 필터링, configuration들어 간 것들 제외 오토 와이어 적용전 코드와 충돌 대비해서.
)       //
//컴포넌트 스캔은 스프링 빈을 쫙 긁어와서 자동으로 스프링 빈으로 등록해줌.
public class AutoAppConfig {
    //@component를 붙은 대상은 자동으로 붙여줌

}
