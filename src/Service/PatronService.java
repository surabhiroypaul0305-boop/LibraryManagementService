package Service;

import Model.Book;
import Model.LoanRecord;
import Model.Patron;
import exception.BookNotFoundException;
import util.IdGenerator;

import java.util.*;

public class PatronService {
    private final Map<String, Patron> patrons = new HashMap<>();

    public void addPatron(String name,String email,String mobile){
       int id = IdGenerator.getInstance().generateId();
       Patron patronData = new Patron();
       patronData.setEmail(email);
       patronData.setMobile(mobile);
       patronData.setName(name);
       patronData.setId(id);

       patrons.put(String.valueOf(id),patronData);

       System.out.println("Patron Added : " + patrons);

    }
    public void updatePatron(String id, String name, String email, String mobile) {
        Patron patron = getPatron(id);
        patron.setName(name);
        patron.setEmail(email);
        patron.setMobile(mobile);
        System.out.println("Patron updated: " + id);
    }
    public Collection<Patron> getAllPatrons() {
        return Collections.unmodifiableCollection(patrons.values());
    }

    public Patron getPatron(String id) {
        Patron patron = patrons.get(id);
        if (patron == null) {
            throw new BookNotFoundException("Patron not found: " + id);
        }
        return patron;
    }

    public List<LoanRecord> getBorrowingHistory(String id) {
        return getPatron(id).getHistory();
    }
}
