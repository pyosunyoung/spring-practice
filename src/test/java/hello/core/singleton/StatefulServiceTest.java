package hello.core.singleton;

public class StatefulServiceTest {

//    private int price;

//    public void order(String name, int price){
//        System.out.println("name: " + name + ", price: " + price);
//        this.price = price; // 여기가 문제.
//    }
    //
    public int order(String name, int price){
        System.out.println("name: " + name + ", price: " + price);
//        this.price = price; // 여기가 문제.
        return price; // 이렇게 설계해야함. 공유시키지 말고 무상태로 바로 리턴되어지게 설계해야함.
    }

//    public int getPrice(){
////        return price;
//    }
}
