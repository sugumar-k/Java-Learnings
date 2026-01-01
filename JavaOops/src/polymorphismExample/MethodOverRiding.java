package polymorphismExample;

public class MethodOverRiding extends MethodOverLoading {
    @Override
    public void showName() {
    System.out.println("ChildName:");
    }
    public void showName(String a) {
        System.out.println("ChildName:"+a);
    }
}