    public class Encapsulation{
        public String name;
        public String age;

        //default constructer.
        Encapsulation(){
        this.name="";
        this.age="";
        }

        //parameterised Constructer:

        Encapsulation(String Name,String Age){
        this.name=Name;
        this.age=Age;
        }
        public void setDefaultNameAge(){
            this.name="Sugumar";
            this.age="24";
        }
        public void getName(){
            System.out.println("Name:"+name);
        }
        public void getAge(){
            System.out.println("Age:"+age);
        }
    }
