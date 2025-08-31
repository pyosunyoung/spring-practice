package hello.core.singleton;

public class SingletonService {

    private static final SingletonService instance = new SingletonService(); // static으로 설정해서 2개 이상객체 생성 방지

    public static SingletonService getInstance() {
        return instance; // 조회할 땐 이녀석만 쓰면 됨. 얘 밖에 가져올 수 없음. private로 호출해서 new로 생성도 못함.
    } // 이렇게 하면 딱 1개의 객체 인스턴스만 존재하게됨.

    private SingletonService() { // 이렇게 밖에선 new로 호출 못하게 설정.

    }

    public void logic(){
        System.out.println("싱글톤 객체 로직 호출");
    }
}
