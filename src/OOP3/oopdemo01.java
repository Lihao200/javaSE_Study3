package OOP3;


public class oopdemo01 {
    public static void main(String[] args) {

    }
}

class Student{
    String username;
    String password;
    String name;
    String gender;
    String birth;

    /**
     * 初始化成员变量
     * @param username
     * @param birth
     * @param name
     * @param gender
     * @param password
     */

    public void init (String  username, String password, String name, String gender, String birth){
        this.name = name;
        this.username = username;
        this.password = password;
        this.gender = gender;
        this.birth = birth;
    }

    public void display(){
        System.out.println("用户名：" + username);
        System.out.println("密码：" + password);
        System.out.println("姓名：" + name);
        System.out.println("性别：" + gender);
        System.out.println("生日：" + birth);
    }
    public void modify(String username) {
        this.username = username;
    }


}

class Granduate extends Student{
    private String subject;
    private String adviser;

    public void init(String username, String password, String name, String gender,
                     String birth, String subject, String adviser)
    {
        super.init(username, password, name, gender, birth);
        this.subject = subject;
        this.adviser = adviser;
    }

    @Override
    public void display() {
        System.out.println(
                "用户名：" + username + "\n" +
                "密码：" + password + "\n" +
                "姓名：" + name + "\n" +
                "性别：" + gender + "\n" +
                "生日：" + birth + "\n" +
                "专业：" + subject + "\n" +
                "指导老师：" + adviser
        );
    }


}