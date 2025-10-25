package OOP;

public class Administrator {
    String password;
    String userName;

    public boolean login(){
        if("zhangsan".equals(userName) && "123".equals(password))
            return true;
            return false;
    }

}
