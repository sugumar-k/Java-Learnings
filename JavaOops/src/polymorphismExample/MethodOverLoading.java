package polymorphismExample;
public class MethodOverLoading{
    public String name="";
    public void  showName(){
        System.out.println("Name:"+this.name);
    }
    public void showName(String a){
        System.out.println("Name:"+a);
    }
}