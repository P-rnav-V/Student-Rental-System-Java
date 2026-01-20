public abstract class User {
    String name;
    String email;

    public User(String name, String email){
        //validation statements to ensure string data is entered
        if (name == null){
            throw new IllegalArgumentException("Error! name not entered");
        }
        if (email == null){
            throw new IllegalArgumentException("Error! email not entered");
        }
        this.name = name;
        this.email = email.toLowerCase();
    }
    //GETTERS: 
    public String nameGetter(){
        return name;
    }
    public String emailGetter(){
        return email;
    }
}
