package main.java.com.library.repository;

import main.java.com.library.model.Patron;
import java.util.*;

public class PatronRepository {
    private Map<String, Patron> patrons = new HashMap<>();

    public void add(Patron patron) {
        patrons.put(patron.getId(), patron);
    }

    public Patron get(String id) {
        return patrons.get(id);
    }
}
