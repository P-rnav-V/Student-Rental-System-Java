
public class Student extends User{
    public Student(String name, String email){
        super(name,email); //uses super to reuse common user fields and validation.
    }
}
