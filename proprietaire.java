import java.util.*;
public class proprietaire {

    private String message ;
    private String name;
    List<Users> AbonnE = new ArrayList<Users>();
    public proprietaire(String name ,String Message){this.name = name;this.message = Message;};
    public String getname(){return this.name;};
    public String getMessage(){return this.message;};
    public void verify(){
          for (Users e : AbonnE) {
                 System.out.println(e.getName() + " a vu le message");
    }
    }
    



}