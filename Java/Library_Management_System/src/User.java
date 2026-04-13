import java.time.LocalDate;

public class User {
    private int id;
    private String name;
    private LocalDate registerDate;

    public User(int userId, String name, LocalDate registerDate){
        this.id = userId;
        this.name = name;
        this.registerDate = registerDate;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public LocalDate getRegisterDate(){ return registerDate; }

    public void setName(String name){ this.name = name; }

    public String toString(){
        return "UserId: " + id + " | Name: " + name + " | Registered on: " + registerDate;
    }
}
