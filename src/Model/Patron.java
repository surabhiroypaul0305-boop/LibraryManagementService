package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patron {
    private String Name;
    private String Email;
    private String Mobile;
    private List<LoanRecord> history = new ArrayList<>();
    private int id;
    public void setName(String name) {
        Name = name;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public void setMobile(String mobile) {
        Mobile = mobile;
    }

    public void addLoan(LoanRecord loan){
        history.add(loan);
    }

    public List<LoanRecord> getHistory(){
        return Collections.unmodifiableList(history);
    }

    public List<LoanRecord> getActiveLoans(){

        return history.stream().filter(c -> c.isActive() == true).toList();
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() { return id; }
    public String getName() { return Name; }

}
